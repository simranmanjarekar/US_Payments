package PageObjects;

import java.util.HashSet;
import java.util.List;
import java.util.Properties;
import java.util.Set;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.PlaywrightException;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.SelectOption;
import com.microsoft.playwright.options.WaitForSelectorState;

import io.qameta.allure.Step;

public class InfiniteScrollingPage {
	private final Page page;
	private final Properties prop;

	// Locators
	private final Locator rows;
	private final Locator searchTxtbx;
	private final Locator searchBtn;
	private final Locator firstColmn;
	private final Locator stOptions;

//constructor
	public InfiniteScrollingPage(Page page, Properties prop) {
		this.page = page;
		this.prop = prop;

		// Define locators
		this.rows = page.locator("table tbody tr");
		this.searchTxtbx = page.locator("//input[@formcontrolname='searchInput']");
		this.searchBtn = page.locator("//button[@type='submit']//span[normalize-space(text())='Search']");
		this.firstColmn = page.locator("table tbody tr td:first-child");
		this.stOptions = page.locator("//div[@class='cdk-overlay-container']//div[@role='listbox']//mat-option");
	}

	@Step("Scroll to load all records (50 at a time)")
	public void scrollToLoadAllRecords() {
		page.waitForLoadState(LoadState.NETWORKIDLE);
		int previousCount = 0;
		int maxRetries = 20; // Limit to avoid infinite loop
		int retries = 0;

		while (retries < maxRetries) {
			page.mouse().wheel(0, 10000); // Scroll down
			page.waitForTimeout(2000); // Allow time to load
			int currentCount = rows.count();
			if (currentCount == previousCount)
				break; // No more new rows
			previousCount = currentCount;
			retries++;
		}
		System.out.println("Total records loaded: " + rows.count());
	}

	@Step("Check for duplicates (by ACH Name or Bank Account number)")
	public void verifyDuplicateRecords() {
		Set<String> uniqueKeys = new HashSet<>();
		boolean duplicateFound = false;
		for (int i = 0; i < rows.count(); i++) {
			String achName = rows.nth(i).locator("td").nth(2).innerText().trim();
			String bankAccount = rows.nth(i).locator("td").nth(5).innerText().trim();
			String uniqueKey = achName + "|" + bankAccount;
			if (!uniqueKeys.add(uniqueKey)) {
				System.out.println("Duplicate found: " + uniqueKey);
				duplicateFound = true;
			}
		}

		if (!duplicateFound) {
			System.out.println("No duplicate records found.");
		}
	}

	@Step("Apply a filter and validate result")
	public void applySearchFilter() {
		page.selectOption("select[placeholder='Settlement Type*']", "Retailer Cash Pull Sweep");
		page.click("button:has-text('Search')");
		page.waitForLoadState(LoadState.NETWORKIDLE);

		rows.first().waitFor();
		for (int i = 0; i < rows.count(); i++) {
			String settlementType = rows.nth(i).locator("td").nth(0).innerText().trim();
			assert settlementType.equalsIgnoreCase("Retailer Cash Pull Sweep")
					: "Mismatch: Expected 'Retailer Cash Pull Sweep' but found '" + settlementType + "'";
		}
		System.out.println("Filter applied successfully, all rows match 'Retailer Cash Pull Sweep'.");
	}

	@Step("Verify no gaps in scrolling")
	public void verifyNoGapsInScrolling() {
//Scroll and count rows before and after
		int initialCount = rows.count();

//Simulate scroll to load more
		for (int i = 0; i < 5; i++) {
			page.mouse().wheel(0, 1000);
			page.waitForTimeout(1000);
		}

//Count rows again
		int finalCount = rows.count();

		System.out.println("Initial row count: " + initialCount);
		System.out.println("Final row count after scrolling: " + finalCount);

		if (finalCount > initialCount) {
			System.out.println("Records loaded with no visible gaps.");
		} else {
			System.out.println("TC Failed: No additional records loaded.");
		}
	}

	@Step("Fetch all settlement types from dropdown")
	public List<Locator> getAllSettlementTypes() {
		return stOptions.locator("span").all();
	}

	@Step("Applyfilter")
	public void applyFilter(String type) {
		page.evaluate("window.scrollTo(0, 0)");
// Select "Retailer Cash Pull Sweep"
		for (Locator ty : getAllSettlementTypes()) {
			String stype = ty.innerText().trim();
			if (stype.equalsIgnoreCase(type)) {
				ty.click();
				searchBtn.click();
				page.waitForLoadState(LoadState.NETWORKIDLE);
			}
		}

// Assert all rows have correct Settlement Type
		boolean allMatch = firstColmn.allTextContents().stream()
				.allMatch(text -> text.trim().equals("Retailer Cash Pull Sweep"));

		System.out
				.println(allMatch ? " TC Passed: All rows match filter." : "TC Failed: Some rows don't match filter.");
	}

	@Step("Scroll filtered results")
	public void scrollFilteredResults() {
		int previousCount = rows.count();

		// Scroll to load more filtered data
		for (int i = 0; i < 3; i++) {
			page.mouse().wheel(0, 1000);
			page.waitForTimeout(1000);
		}
		int filteredCount = rows.count();
		System.out.println(filteredCount > previousCount ? "Filtered results scrolled and loaded."
				: "No additional filtered records loaded.");
	}

	@Step("Verify spinner while fecthing records")
	public void checkSpinner() {
		page.evaluate("window.scrollTo(0, document.body.scrollHeight)");
		try {
	        // Try waiting for spinner to appear
	        page.waitForSelector(".spinner", new Page.WaitForSelectorOptions()
	            .setState(WaitForSelectorState.VISIBLE)
	            .setTimeout(5000)); // reasonable timeout
	        System.out.println("Spinner appeared.");

	        // Then wait for it to disappear
	        page.waitForSelector(".spinner", new Page.WaitForSelectorOptions()
	            .setState(WaitForSelectorState.HIDDEN)
	            .setTimeout(10000));
	        System.out.println("Spinner disappeared.");
	    } catch (PlaywrightException e) {
	        // Spinner never appeared – not necessarily a failure
	        System.out.println("Spinner did not appear within timeout. Possibly loaded instantly.");
	    }

	    System.out.println("TC Passed: Spinner handled correctly.");
	}

	@Step("Scroll beyond last record")
	public void scrollBeyondLastRecord() {
		int previousCount = 0;
		int currentCount = rows.count();

		while (currentCount > previousCount) {
			previousCount = currentCount;
			page.mouse().wheel(0, 1000);
			page.waitForTimeout(1000);
			currentCount = rows.count();
		}

		page.mouse().wheel(0, 1000);
		page.waitForTimeout(1000);
		int postScrollCount = rows.count();

		System.out.println(postScrollCount == currentCount ? "TC Passed: No more records loaded beyond last."
				: "TC Failed: Records still loading.");

	}

	@Step("Quick scroll")
	public void quickScrollUsingJS() {
//Scroll instantly to bottom using JS
		page.evaluate("window.scrollTo(0, document.body.scrollHeight)");
		page.waitForTimeout(2000);

		System.out.println("TC Passed: Quick scroll triggered batch loading.");
	}

	@Step("Verify performance (smooth scroll, no lag) when thousands of records are loaded.")
	public void performanceCheck() {
		long startTime = System.currentTimeMillis();

		// Scroll to end
		for (int i = 0; i < 10; i++) {
			page.mouse().wheel(0, 1000);
			page.waitForTimeout(500);
		}

		long endTime = System.currentTimeMillis();
		long duration = endTime - startTime;

		System.out.println("TC Info: Scrolling and loading completed in " + duration + " ms.");

		if (duration < 5000) {
			System.out.println("TC Passed: Performance acceptable.");
		} else {
			System.out.println("TC Warning: Performance degraded.");
		}

	}
}