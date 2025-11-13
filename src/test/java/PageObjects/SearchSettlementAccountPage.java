package PageObjects;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;

import com.aventstack.extentreports.Status;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitForSelectorState;

import Utilities.ExtentManager;
import io.qameta.allure.Step;

public class SearchSettlementAccountPage {
	private final Page page;
	private final Properties prop;
	
	//Locators
    private final Locator searchTxtbx;
    private final Locator searchBtn;
    private final Locator name;
    private final Locator rows;
    private final Locator ACHName;
    private final Locator bankAccount;
    private final Locator routingNo;
    private final Locator settlementTypes;
    private final Locator stOptions;
    private final Locator defaultState;
    private final Locator noDataFoundTxt;

//constructor
public SearchSettlementAccountPage(Page page, Properties prop) {
	this.page = page;
    this.prop = prop;
    
 // Define locators
    this.searchTxtbx = page.locator("//input[@formcontrolname='searchInput']");
    this.searchBtn = page.locator("//button[@type='submit']//span[normalize-space(text())='Search']");
    this.name = page.locator("//td[@data-mobile-label='Name']");
    this.ACHName=page.locator("//td[@data-mobile-label='ACH Name']");
    this.bankAccount=page.locator("//td[@data-mobile-label='BankAccount - Routing Number']//div[@class='account-title']");
    this.routingNo=page.locator("//td[@data-mobile-label='BankAccount - Routing Number']//div[@class='secondary-text']");
    this.rows=page.locator("//tbody[@class='mdc-data-table__content']//tr");
    this.settlementTypes=page.locator("//*[@formcontrolname='settlementType']");
    this.stOptions=page.locator("//div[@class='cdk-overlay-container']//div[@role='listbox']//mat-option");
    this.defaultState=page.locator("//*[@formcontrolname='settlementType']//span//span");
    this.noDataFoundTxt=page.locator("//div[normalize-space()='No data found']");
}


private void logInfo(String message) {
	if (ExtentManager.getTest() != null) {
		ExtentManager.getTest().log(Status.INFO, message);
	}
}

@Step("Visibility of search button")
public void visibilityOfSearchTxtbx() {
    logInfo("Checking visibility of search textbox");
    assertTrue(searchTxtbx.isVisible(), "Search textbox is not present");
}

@Step("Get first row name")
public String getFirstName() {
    String nameText = name.first().innerText().trim();
    logInfo("First row name: " + nameText);
    return nameText;
}

@Step("Get first row ACH name")
public String getFirstACHName() {
    String achName = ACHName.first().innerText().trim();
    logInfo("First row ACH name: " + achName);
    return achName;
}

@Step("Get first row account number")
public String getFirstAccNo() {
    String accNo = bankAccount.first().innerText().trim();
    logInfo("First row account number: " + accNo);
    return accNo;
}

@Step("Validate no data found for searched name")
public void noDataFoundForSearchedName() {
    noDataFoundTxt.waitFor(new Locator.WaitForOptions().setTimeout(5000));
    logInfo("No data found for searched name");
    assertTrue(noDataFoundTxt.isVisible(), "'No data found' message should be visible but wasn't.");
}

public void waitForLoadingToDisappear() {
    Locator loader = page.locator(".loadingBackdrop");
    if (loader.isVisible()) {
        loader.waitFor(new Locator.WaitForOptions()
            .setState(WaitForSelectorState.HIDDEN)
            .setTimeout(10000));
    }
}

@Step("Get first row routing number")
public String getFirstRoutingNo() {
    String routing = routingNo.first().innerText().trim();
    logInfo("First row routing number: " + routing);
    return routing;
}

@Step("Get actual first row name")
public String getActualFirstName() {
    rows.first().waitFor(new Locator.WaitForOptions().setTimeout(3000));
    String actualName = name.first().innerText().trim();
    logInfo("Actual first row name: " + actualName);
    return actualName;
}

@Step("Get actual first row ACH name")
public String getActualFirstACHName() {
    rows.first().waitFor(new Locator.WaitForOptions().setTimeout(3000));
    String actualACH = ACHName.first().innerText().trim();
    logInfo("Actual first row ACH name: " + actualACH);
    return actualACH;
}

@Step("Get actual first row account number")
public String getActualFirstAccNo() {
    rows.first().waitFor(new Locator.WaitForOptions().setTimeout(3000));
    String actualAcc = bankAccount.first().innerText().trim();
    logInfo("Actual first row account number: " + actualAcc);
    return actualAcc;
}

@Step("Get actual first row routing number")
public String getActualFirstRoutingNo() {
    rows.first().waitFor(new Locator.WaitForOptions().setTimeout(3000));
    String actualRouting = routingNo.first().innerText().trim();
    logInfo("Actual first row routing number: " + actualRouting);
    return actualRouting;
}

@Step("Search for full name: {fullName}")
public void searchFullName(String fullName) {
	logInfo("Searching for name: " + fullName);
    searchTxtbx.fill(fullName);
    searchBtn.click();
    page.waitForLoadState(LoadState.NETWORKIDLE);
    waitForLoadingToDisappear();
}

@Step("Fetch all settlement types from dropdown")
public List<Locator> getAllSettlementTypes() {
    logInfo("Fetching all settlement types from dropdown");
    return stOptions.locator("span").all();
}

@Step("Clicking on settlement types")
public void clickOnSettlementTypes() {
    logInfo("Clicking on settlement types dropdown");
    settlementTypes.click();
}


private boolean isValidSettlementType(String actualType) {
    return actualType.equalsIgnoreCase("Biller Payouts") ||
           actualType.equalsIgnoreCase("Retailer Cash Pull Sweep") ||
           actualType.equalsIgnoreCase("Retailer Daily Sweep");
}

@Step("Clicking on Reset button")
public void clickOnResetButton() {
    logInfo("Clicking on Reset button");
    page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Reset")).click();
    page.waitForLoadState(LoadState.NETWORKIDLE);
}

@Step("Select settlement type: {expectedType}")
public void selectSpecificType(String expectedType) {
    logInfo("Selecting settlement type: " + expectedType);
    for (Locator type : getAllSettlementTypes()) {
        String stype = type.innerText().trim();
        if (stype.equalsIgnoreCase(expectedType)) {
            logInfo("Matched dropdown type: " + stype);
            type.click();
            searchBtn.click();
            page.waitForTimeout(5000);
            //rows.first().waitFor(new Locator.WaitForOptions().setTimeout(3000));

            int rowCount = rows.count();
            logInfo("Number of rows after selection: " + rowCount);

            if (expectedType.equalsIgnoreCase("All")) {
                if (rowCount == 0) {
                    logInfo("No results found for 'All'");
                } else {
                    logInfo("'All' selected. Validating each row's type.");
                    for (int i = 0; i < rowCount; i++) {
                        String actualType = rows.nth(i).locator("td").nth(0).innerText().trim();
                        if (!isValidSettlementType(actualType)) {
                            logInfo("Unexpected type: " + actualType);
                        }
                    }
                }
            } else {
                if (rowCount == 0) {
                    logInfo("No results found for type: " + expectedType);
                } else {
                    for (int i = 0; i < rowCount; i++) {
                        String actualType = rows.nth(i).locator("td").nth(0).innerText().trim();
                        assert actualType.equalsIgnoreCase(expectedType)
                            : "Mismatch: Expected '" + expectedType + "', found '" + actualType + "'";
                    }
                    logInfo("All rows match expected type: " + expectedType);
                }
            }
            break;
        }
    }
}

@Step("Select settlement type: {expectedType} and search for: {searchText}")
public void selectSpecificTypeAndSearchText(String expectedType) {
    Locator nameCell = rows.nth(1).locator("td").nth(1);
    String searchText = nameCell.innerText().trim();
    logInfo("Search text from row: " + searchText);

    for (Locator type : getAllSettlementTypes()) {
        String stype = type.innerText().trim();
        if (stype.equalsIgnoreCase(expectedType)) {
            logInfo("Selecting dropdown value: " + stype);
            type.click();

            searchTxtbx.fill(searchText);
            logInfo("Filled search box with text: " + searchText);
            searchBtn.click();

            rows.first().waitFor(new Locator.WaitForOptions().setTimeout(5000));
            int rowCount = rows.count();
            logInfo("Rows found after search: " + rowCount);

            if (rowCount == 0) {
                logInfo("No matching results for type: " + expectedType + " and search: " + searchText);
            } else {
                boolean matchFound = false;
                for (int i = 0; i < rowCount; i++) {
                    String rowText = rows.nth(i).textContent().toLowerCase();
                    Locator typeCell = rows.nth(i).locator("td").nth(0);
                    Locator namecell = rows.nth(i).locator("td").nth(1);
                    String actualType = typeCell.innerText().trim();
                    String actualName = namecell.innerText().trim();

                    if (actualType.equalsIgnoreCase(expectedType) &&
                        actualName.toLowerCase().contains(searchText.toLowerCase())) {
                        logInfo("Matched row " + (i + 1) + ": " + actualType + " | " + actualName);
                        matchFound = true;
                    } else {
                        logInfo("Unmatched row " + (i + 1) + ": " + actualType + " | " + actualName);
                    }
                }

                if (!matchFound) {
                    throw new AssertionError("No matching rows for type '" + expectedType +
                                             "' and search '" + searchText + "'");
                }
            }
            break;
        }
    }
}

@Step("Validate if record is filtered correctly for name: {expectedName}")
public void validateSearchedFullName(String expectedName, String actualName) {
    logInfo("Validating searched full name. Expected: " + expectedName + ", Actual: " + actualName);
    assertTrue(actualName.equalsIgnoreCase(expectedName),
        "Expected name '" + expectedName + "' but found '" + actualName + "'");
}

@Step("Validate all records contain partial name: {partialName}")
public void validatePartialNameInResults(String partialName) {
    rows.first().waitFor(new Locator.WaitForOptions().setTimeout(5000));
    int rowCount = rows.count();
    logInfo("Rows found: " + rowCount + " for partial name: " + partialName);
    assertTrue(rowCount > 0, "No rows found for partial name: " + partialName);

    for (int i = 0; i < rowCount; i++) {
        Locator nameCell = rows.nth(i).locator("td").nth(1);
        String actualName = nameCell.innerText().trim();
        logInfo("Row " + (i + 1) + " name: " + actualName);
        assertTrue(actualName.toLowerCase().contains(partialName.toLowerCase()),
            "Row " + (i + 1) + " name '" + actualName + "' does not contain partial '" + partialName + "'");
    }
}

@Step("Validate all records contain partial name: {partialName}")
public void validatePartialACHNameInResults(String partialName) {
    rows.first().waitFor(new Locator.WaitForOptions().setTimeout(5000));
    int rowCount = rows.count();
    logInfo("Rows found: " + rowCount + " for partial name: " + partialName);
    assertTrue(rowCount > 0, "No rows found for partial name: " + partialName);

    for (int i = 0; i < rowCount; i++) {
        Locator nameCell = rows.nth(i).locator("td").nth(2);
        String actualName = nameCell.innerText().trim();
        logInfo("Row " + (i + 1) + " name: " + actualName);
        assertTrue(actualName.toLowerCase().contains(partialName.toLowerCase()),
            "Row " + (i + 1) + " name '" + actualName + "' does not contain partial '" + partialName + "'");
    }
}

@Step("Validate settlement type dropdown")
public void validateSettlementTypeDropdown() {
    List<String> sTypesFromUI = new ArrayList<>();
    for (Locator type : getAllSettlementTypes()) {
        sTypesFromUI.add(type.textContent().trim());
    }
    List<String> expectedTypes = Arrays.asList("All", "Biller Payouts", "Retailer Cash Pull Sweep", "Retailer Daily Sweep");

    logInfo("Dropdown types from UI: " + sTypesFromUI);
    logInfo("Expected dropdown types: " + expectedTypes);

    assertEquals(sTypesFromUI, expectedTypes,
        "Settlement type options do not match.\nExpected: " + expectedTypes + "\nActual: " + sTypesFromUI);
}

@Step("Validate reset filter functionality")
public void validateResetFilter() {
    logInfo("Validating if dropdown reset to default (All)");
    assertTrue(defaultState.isVisible(), "Dropdown doesn't return to default(All)");
}}
