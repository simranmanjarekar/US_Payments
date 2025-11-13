package TestSuite;

import org.apache.commons.lang3.RandomStringUtils;
import org.testng.annotations.Test;

import BaseTest.BaseClass;
import PageObjects.LoginPage;
import PageObjects.AddNewSettlementAccountPage;
import io.qameta.allure.Description;

public class AddNewSettlementAccount extends BaseClass {
	String retailer="ATM SIX";

	@Test(priority = 0)
	@Description("Navigate to URL and validate login functionality")
	public void navigateToUSPaymentUrlTest() {
	    lp.navigateToUrl();
	    lp.validateLoginPage();
	}

	@Test(priority = 1,dependsOnMethods = {"navigateToUSPaymentUrlTest"})
	@Description("Enter valid credentials and validate dashboard page")
	public void loginTest() {
	    lp.login();
	    lp.validateDashboardPage();
	}

	@Test(priority = 2,dependsOnMethods = {"loginTest"})
	@Description("Click on settlement option and validate settlement account page is displayed ")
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
	}


	@Test(priority = 4,dependsOnMethods = {"SAPageVisibilityTest"})
	@Description("Click on '+' button and validate add settlement account page is displayed ")
	public void AddSAPageVisibilityTest() {
	    sa.clickOnPlusBtn();
	    sa.validateAddSAPage();
	}

	@Test(priority = 4,dependsOnMethods = {"AddSAPageVisibilityTest"})
	@Description("Without selecting the option from the Settlement Type dropdown and click on Add button, error msg is displayed")
	public void errorMsgForClickOnAddBtnWithoutSelectionTest() {
	    sa.clickOnAddBtn();
	    sa.validateErrorOnClickOnAddbtn();
	}

	@Test(priority = 5,dependsOnMethods = {"AddSAPageVisibilityTest"})
	@Description("Validate settlement type dropdown")
	public void validateSettlementDropdownOptionsTest() {
	    sa.clickOnSettlementTypeCombo();
	    sa.validateSTOptions();
	}

	@Test(priority = 6,dependsOnMethods = {"AddSAPageVisibilityTest"})
	@Description("Select 'Biller Payouts' from the settlement type dropdown and validate selection")
	public void selectBillerPayoutsTest() {
	    sa.iterateOverEachSettlementTypeAndValidate("Biller Payouts");
	}

	@Test(priority = 7,dependsOnMethods = {"AddSAPageVisibilityTest"})
	@Description("Select 'Retailer Cash Pull Sweep' from the settlement type dropdown and validate selection")
	public void selectRetailerCashPullSweepPayoutsTest() {
	    sa.clickOnSettlementTypeCombo();
	    sa.iterateOverEachSettlementTypeAndValidate("Retailer Cash Pull Sweep");
	}

	@Test(priority = 8,dependsOnMethods = {"AddSAPageVisibilityTest"})
	@Description("Select 'Retailer Daily Sweep' from the settlement type dropdown and validate selection")
	public void selectRetailerDailySweepTest() {
	    sa.clickOnSettlementTypeCombo();
	    sa.iterateOverEachSettlementTypeAndValidate("Retailer Daily Sweep");
	}

	@Test(priority = 9,dependsOnMethods = {"AddSAPageVisibilityTest"})
	@Description("Leave all fields blank and click Add to validate error message is displayed")
	public void clickingOnAddWithAllFieldsBlankTest() {
	    sa.clickOnAddBtn();
	    sa.validateErrorOnClickOnAddbtn();
	}

	@Test(priority = 10,dependsOnMethods = {"AddSAPageVisibilityTest"})
	@Description("Select a valid retailer/biller from the settlement subtype dropdown")
	public void selectingValidRetailerOrBillerTest() {
	    sa.clickOnSettlementSubTypeCombo();
	    sa.selectSettlementSubTypeComboOption(retailer);
	    sa.validateSettlementSubTypeSelection();
	}

	@Test(priority = 11,dependsOnMethods = {"AddSAPageVisibilityTest"})
	@Description("Enter an existing name to validate error message for duplicate name")
	public void enterExistingName() {
	    sa.setName("Al's Exxon");
	    sa.validateErrorDisplayedForExistingName();
	}

	@Test(priority = 12,dependsOnMethods = {"AddSAPageVisibilityTest"})
	@Description("Enter a valid name (random string) and validate no error is displayed")
	public void enterValidNameTest() {
		String randomName = retailer+RandomStringUtils.randomAlphabetic(23);
		System.out.println("Generated Settlement Name: " + randomName);
	    sa.setName(randomName);
	    sa.validateNameLimit();
	    sa.validateNoErrorDisplayedForValidName();
	}

	@Test(priority = 13,dependsOnMethods = {"AddSAPageVisibilityTest"})
	@Description("Enter a valid ACH name with a maximum length of 16 characters")
	public void enterValidACHNameTest() {
		String randomACHName = retailer+ RandomStringUtils.randomAlphabetic(9);
		System.out.println("Generated Settlement ACH Name: " + randomACHName);
	    sa.setACHName(randomACHName);
	    sa.validateACHNameLimitAndNoErrorDisplayed();
	}

	@Test(priority = 14,dependsOnMethods = {"AddSAPageVisibilityTest"})
	@Description("Enter valid hours, minutes, and AM/PM time and validate no error is displayed")
	public void enterValidHoursMinutesAM_PMTest() {
	    sa.setHourMinutesAMFields("3", "15", "PM");
	    sa.validateNoErrorDisplayedForValidHoursMinutes();
	}

	@Test(priority = 15,dependsOnMethods = {"AddSAPageVisibilityTest"})
	@Description("Enter a valid number in the Float Duration field and validate no error is displayed")
	public void enterValidNumberInFloatDurationTest() {
	    sa.enterFloatDuration("5");
	    sa.validateNoErrorDisplayedForValidFloatDuration();
	}

	@Test(priority = 16,dependsOnMethods = {"AddSAPageVisibilityTest"})
	@Description("Enter a valid bank account number with a maximum length of 17 digits and validate no error is displayed")
	public void enterBankAccTest() {
		String randomBankAccName = RandomStringUtils.randomNumeric(17);
		System.out.println("Generated bank account no: " + randomBankAccName);
	    sa.enterBankAccount(randomBankAccName);
	    sa.validateBankAccNoLimitAndNoErrorDisplayed();
	}

	@Test(priority = 17,dependsOnMethods = {"AddSAPageVisibilityTest"})
	@Description("Enter a valid routing number with exactly 9 digits and validate no error is displayed")
	public void enterRoutineNumberTest() {
		String randomRoutineNoName = RandomStringUtils.randomNumeric(9);
		System.out.println("Generated Routine No: " + randomRoutineNoName);
	    sa.enterRoutineNumber(randomRoutineNoName);
	    sa.validateRoutineNoNoLimitAndNoErrorDisplayed();
	}

	@Test(priority = 18,dependsOnMethods = {"AddSAPageVisibilityTest"})
	@Description("Select a valid standard class code from the dropdown")
	public void selectValidStandardClassCodeTest() {
	    sa.selectStandardClassCode("ABC");
	    sa.validateNoErrorDisplayedForValidStandardCC();
	}

	@Test(priority = 19,dependsOnMethods = {"AddSAPageVisibilityTest"})
	@Description("Select a valid net type from the dropdown")
	public void selectValidNetTypeTest() {
	    sa.selectNetType("Net");
	    sa.validateNoErrorDisplayedForNetType();
	}

	@Test(priority = 20,dependsOnMethods = {"AddSAPageVisibilityTest"})
	@Description("Select a valid ACH transfer time from the dropdown")
	public void selectACHXferTimeTest() {
	    sa.selectACHXferTime("02:00 PM (C)");
	    sa.validateNoErrorDisplayedForACHXferTime();
	}

	@Test(priority = 21,dependsOnMethods = {"AddSAPageVisibilityTest"})
	@Description("Select a valid chargeback type from the dropdown")
	public void selectChargeBackTypeTest() {
	    sa.selectChargeBackType("Aggregate");
	    sa.validateNoErrorDisplayedForChargeBackType();
	}

	@Test(priority = 22,dependsOnMethods = {"AddSAPageVisibilityTest"})
	@Description("Select a valid ACH batch group option from the dropdown")
	public void selectACHBatchGroupTest() {
	    sa.selectACHBatchGroup("By Location");
	    sa.validateNoErrorDisplayedForACHBatchGroup();
	}

	@Test(priority = 23,dependsOnMethods = {"AddSAPageVisibilityTest"})
	@Description("Enable the Addenda Record toggle button and validate functionality")
	public void enabledAddendaToggBtnTest() {
	    sa.clickOnAddendaToggleBtn();
	    sa.validateAddendaToggBtn();
	}

	@Test(priority = 24,dependsOnMethods = {"AddSAPageVisibilityTest"})
	@Description("Enable the Breakdown toggle button and click on the Add button, then validate success message")
	public void enabledBreakdownBtnAndClickOnAddBtn() {
	    sa.clickOnBreakdownToggleBtn();
	    sa.validateBreakdownToggBtn();
	    sa.clickOnAddBtn();
	    sa.validateSAccMessage();
	}

}
