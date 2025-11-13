package PageObjects;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import java.util.List;
import java.util.Properties;

import com.aventstack.extentreports.Status;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import Utilities.ExtentManager;
import io.qameta.allure.Step;

public class DeleteSettlementAccountPage {
	
	private final Page page;
	private final Properties prop;
	
	//Locators
    private final Locator deleteConfirmBox;
    private final Locator deleteYesBtn;
    private final Locator deleteNoBtn;
    private final Locator SASuccessfulTxt;
    private final Locator rows;

//constructor
public DeleteSettlementAccountPage(Page page, Properties prop) {
	this.page = page;
    this.prop = prop;
    
 // Define locators
    this.deleteConfirmBox = page.locator("//*[text()='to delete this Settlement Account?']");
    this.deleteYesBtn = page.locator("//*[text()='YES']");
    this.deleteNoBtn = page.locator("//*[text()='NO']");
    this.SASuccessfulTxt=page.locator("//div[@class='simple-notification-wrapper bottom right']//div//div//div[2]");
    this.rows=page.locator("//tbody[@class='mdc-data-table__content']//tr");
}

private void logInfo(String message) {
	if (ExtentManager.getTest() != null) {
		ExtentManager.getTest().log(Status.INFO, message);
	}
}

@Step("Clicking on delete settlement account button")
public void clickOnDeleteAccBtn() {
	logInfo("Clicking on delete settlement account button");
	page.getByTitle("Delete").first().click();
}

@Step("Clicking on delete YES button")
public void clickOnDeleteYesBtn() {
	logInfo("Clicking on YES button in confirmation popup");
	deleteYesBtn.click();
}

public void deletingMultipleSA() {
    logInfo("Deleting multiple settlement accounts");

    while (true) {
        Locator deleteBtn = page.getByTitle("Delete").first();
        if (deleteBtn.isVisible()) {
            deleteBtn.click();
            deleteYesBtn.click();
            SASuccessfulTxt.waitFor(new Locator.WaitForOptions().setTimeout(5000));
            SearchSettlementAccountPage ss = new SearchSettlementAccountPage(page, prop);
            ss.waitForLoadingToDisappear();
            ss.searchFullName("ATM SIX"); // Re-search after delete
        } else {
            break; // No more delete buttons
        }
    }
}


@Step("Clicking on delete NO button")
public void clickOnDeleteNoBtn() {
	logInfo("Clicking on NO button in confirmation popup");
	deleteNoBtn.click();
}

@Step("Validate delete settlement account success message")
public void validateDeleteSAccMessage() {
	SASuccessfulTxt.waitFor(new Locator.WaitForOptions().setTimeout(3000));
	String actualMessage = SASuccessfulTxt.textContent().trim();
	logInfo("Delete success message displayed: " + actualMessage);
	assertEquals(actualMessage, "deleted successfully!",
			"Settlement Account delete operation failed. Found message: " + actualMessage);
}

@Step("Validating confirmation popup visibility")
public void validateDeleteConfirmationPopup() {
	logInfo("Checking if delete confirmation popup is visible");
	assertTrue(deleteConfirmBox.isVisible(), "Delete confirmation pop-up is not displayed.");
}

@Step("Refreshing the page")
public void refreshPage() {
	logInfo("Refreshing the page");
	page.reload();
}

@Step("Verifying deleted record is not present")
public void verifyDeletedRecord() {
	boolean isVisible = rows.first().isVisible();
	logInfo("Checking if deleted record is visible: " + isVisible);
	assertFalse(isVisible, "Record is not deleted successfully");
}
}
