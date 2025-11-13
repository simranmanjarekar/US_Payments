package TestSuite;

import java.util.Properties;

import org.testng.annotations.Test;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import BaseTest.BaseClass;
import PageObjects.LoginPage;
import PageObjects.AddNewSettlementAccountPage;
import io.qameta.allure.Description;

public class DeleteSettlementAccount extends BaseClass {
	public String name="";

	@Test(priority = 0)
    @Description("Navigate to the US Payments login page and validate login functionality")
    public void navigateToUSPaymentUrlTest() {
        lp.navigateToUrl();
        lp.validateLoginPage();
    }

    @Test(priority = 1)
    @Description("Login with valid credentials and validate the dashboard page is displayed")
    public void loginTest() {
        lp.login();
        lp.validateDashboardPage();
    }

    @Test(priority = 2)
    @Description("Navigate to the Settlement Account page and validate its visibility")
    public void SAPageVisibilityTest() {
        sa.clickOnSettlementBtn();
        sa.clickOnSettlementSetupBtn();
        sa.validateSAPage();
    }

    @Test(priority=3)
    @Description("Click on the delete button of a Settlement Account and validate confirmation pop-up appears")
    public void verifyDeletConfirmationPopupTest() {
        ds.clickOnDeleteAccBtn();
        ds.validateDeleteConfirmationPopup();
    }

    @Test(priority=4)
    @Description("Cancel the deletion operation by clicking 'No' and validate the Settlement Account page is still visible")
    public void cancelDeleteOperationTest() {
        ds.clickOnDeleteNoBtn();
        sa.validateSAPage();
        name = ss.getFirstName();
    }

    @Test(priority=5)
    @Description("Click on the delete button again and validate the confirmation pop-up is displayed")
    public void clickOnDeleteBtnAgainTest() {
        ds.clickOnDeleteAccBtn();
        ds.validateDeleteConfirmationPopup();
    }

    @Test(priority=6)
    @Description("Confirm the deletion operation by clicking 'Yes' and validate that the Settlement Account is deleted successfully")
    public void confirmDeleteOperationTest() {
        ds.clickOnDeleteYesBtn();
        ds.validateDeleteSAccMessage();
    }

    @Test(priority=7)
    @Description("Validate that the deleted record is no longer visible after refreshing the page")
    public void validateDeletedRecord() {
        ds.refreshPage();
        ss.searchFullName(name);
        ds.verifyDeletedRecord();
    }
}
