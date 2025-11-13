package TestSuite;

import org.apache.commons.lang3.RandomStringUtils;
import org.testng.annotations.Test;

import BaseTest.BaseClass;
import PageObjects.LoginPage;
import PageObjects.AddNewSettlementAccountPage;
import io.qameta.allure.Description;

public class UpdateSettlementAccount extends BaseClass {
	String retailer="ATM THREE";
	String biller="AEP-APC";
	
	@Test(priority = 0)
    @Description("Navigate to USPayments URL and verify that the login page is displayed.")
    public void navigateToUSPaymentUrlTest() {
        lp.navigateToUrl();
        lp.validateLoginPage();
    }

    @Test(priority = 1)
    @Description("Login with valid credentials and verify that the dashboard is displayed.")
    public void loginTest() {
        lp.login();
        lp.validateDashboardPage();
    }

    @Test(priority = 2)
    @Description("Navigate to Settlement Account page and verify that the page is visible.")
    public void SAPageVisibilityTest() {
        sa.clickOnSettlementBtn();
        sa.clickOnSettlementSetupBtn();
        sa.validateSAPage();
    }
    
	@Test(priority = 3, dependsOnMethods = {"SAPageVisibilityTest"})
	@Description("Delete existing settlement account if present and validate it no longer exists")
	public void DeleteExistingSA() {
	    ss.searchFullName(retailer);
	    ds.deletingMultipleSA(); 
	    ss.searchFullName(retailer); 
	    ss.noDataFoundForSearchedName(); 
	    ss.searchFullName(biller);
	    ds.deletingMultipleSA(); 
	    ss.searchFullName(biller); 
	    ss.noDataFoundForSearchedName(); 	    
	    ss.clickOnResetButton();
	}

    @Test(priority = 3)
    @Description("Click the Edit button and verify that the Settlement Account edit page is displayed.")
    public void editPageVisibilityTest() {
        us.clickOnEdit();
        us.visibilityOfEditSAPage();
    }

    @Test(priority = 4)
    @Description("Verify the availability and status of the Settlement Type dropdown.")
    public void verifyStatusOfSettlementTypeDropdrown() {
        us.verifySettlementTypeDrodown();
    }

    @Test(priority = 5)
    @Description("Deselect existing biller/retailer and select a valid retailer or biller.")
    public void selectingValidRetailerOrBillerTest() {
    	page.waitForTimeout(5000);
    	if(us.subType().equalsIgnoreCase("Biller")) {
        sa.clickOnSettlementSubTypeCombo();
        us.deselectBiller_Retailer();
        sa.selectSettlementSubTypeComboOption(biller);
        sa.validateSettlementSubTypeSelection();
    	}
    	if(us.subType().equalsIgnoreCase("Retailer")) {
    		sa.clickOnSettlementSubTypeCombo();
            us.deselectBiller_Retailer();
            sa.selectSettlementSubTypeComboOption(retailer);
            sa.validateSettlementSubTypeSelection();
    	}
    }

    @Test(priority = 6)
    @Description("Enter an existing name and validate that an error is displayed.")
    public void enterExistingName() {
        sa.setName("Al's Exxon");
        sa.validateErrorDisplayedForExistingName();
    }

    @Test(priority = 7)
    @Description("Enter a valid unique name within the allowed limit and verify no error is displayed.")
    public void enterValidNameTest() {
    	if(us.subType().equals("Retailer")) {
    	String randomName = retailer+RandomStringUtils.randomAlphabetic(21);
		System.out.println("Generated Settlement Name: " + randomName);
	    sa.setName(randomName);
    	}
    	if(us.subType().equals("Biller")) {
    		String randomName = biller+RandomStringUtils.randomAlphabetic(23);
    		System.out.println("Generated Settlement Name: " + randomName);
    	    sa.setName(randomName);	
    	}
        sa.validateNameLimit();
        sa.validateNoErrorDisplayedForValidName();
    }

    @Test(priority = 8)
    @Description("Enter a valid ACH name of 16 characters and verify that no validation errors occur.")
    public void enterValidACHNameTest() {
    	if(us.subType().equals("Retailer")) {
    	String randomACHName = retailer+ RandomStringUtils.randomAlphabetic(7);
		System.out.println("Generated Settlement ACH Name: " + randomACHName);
	    sa.setACHName(randomACHName);
    	}
    	if(us.subType().equals("Biller")) {
    		String randomACHName = biller+RandomStringUtils.randomAlphabetic(9);
    		System.out.println("Generated Settlement ACH Name: " + randomACHName);
    	    sa.setACHName(randomACHName);
    	}
    	
        sa.validateACHNameLimitAndNoErrorDisplayed();
    }

    @Test(priority = 9)
    @Description("Enter valid Hour, Minute, and AM/PM values and verify there are no errors.")
    public void enterValidHoursMinutesAM_PMTest() {
        us.setHourMinutesAMFields("3", "15", "PM");
        sa.validateNoErrorDisplayedForValidHoursMinutes();
    }

    @Test(priority = 10)
    @Description("Enter a valid number in Float Duration and validate that no error is shown.")
    public void enterValidNumberInFloatDurationTest() {
        us.enterFloatDuration("5");
        sa.validateNoErrorDisplayedForValidFloatDuration();
    }

    @Test(priority = 11)
    @Description("Enter a valid 17-digit bank account number and verify proper handling without errors.")
    public void enterBankAccTest() {
        sa.enterBankAccount(RandomStringUtils.randomNumeric(17));
        sa.validateBankAccNoLimitAndNoErrorDisplayed();
    }

    @Test(priority = 12)
    @Description("Enter a valid 9-digit routing number and ensure it is accepted without errors.")
    public void enterRoutineNumberTest() {
        sa.enterRoutineNumber(RandomStringUtils.randomNumeric(9));
        sa.validateRoutineNoNoLimitAndNoErrorDisplayed();
    }

    @Test(priority = 13)
    @Description("Select a valid Standard Class Code and verify no error appears.")
    public void selectValidStandardClassCodeTest() {
        us.selectStandardClassCode("ABC");
        sa.validateNoErrorDisplayedForValidStandardCC();
    }

    @Test(priority = 14)
    @Description("Select a valid Net Type from the dropdown and verify no validation errors occur.")
    public void selectValidNetTypeTest() {
        us.selectNetType("No Net");
        sa.validateNoErrorDisplayedForNetType();
    }

    @Test(priority = 15)
    @Description("Select a valid ACH Transfer Time and ensure it is accepted without errors.")
    public void selectACHXferTimeTest() {
        us.selectACHXferTime("02:00 AM (A)");
        sa.validateNoErrorDisplayedForACHXferTime();
    }

    @Test(priority = 16)
    @Description("Select a valid Chargeback Type and verify no error is displayed.")
    public void selectChargeBackTypeTest() {
        us.selectChargeBackType("NOT ALLOWED");
        sa.validateNoErrorDisplayedForChargeBackType();
    }

    @Test(priority = 17)
    @Description("Select a valid ACH Batch Group option and ensure it is accepted without error.")
    public void selectACHBatchGroupTest() {
        us.selectACHBatchGroup("By Location Brand");
        sa.validateNoErrorDisplayedForACHBatchGroup();
    }

    @Test(priority = 18)
    @Description("Toggle the Addenda option and verify it is enabled successfully.")
    public void enabledAddendaToggBtnTest() {
        sa.clickOnAddendaToggleBtn();
        sa.validateAddendaToggBtn();
    }

    @Test(priority = 19)
    @Description("Enable the Breakdown toggle and click Update button, then verify success message is shown.")
    public void enabledBreakdownBtnAndClickOnAddBtn() {
    	if(sa.checkVisibilityOfBreadkdownToggleBtn()) {
        sa.clickOnBreakdownToggleBtn();
        sa.validateBreakdownToggBtn();
        }
        us.clickOnUpdateBtn();
        us.validateUpdateSAccMessage();
    }
}