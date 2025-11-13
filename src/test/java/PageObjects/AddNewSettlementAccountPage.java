package PageObjects;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertListContains;
import static org.testng.Assert.assertTrue;
import static org.testng.Assert.fail;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Properties;
import java.util.regex.Pattern;

import org.testng.Assert;

import com.aventstack.extentreports.Status;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.TimeoutError;
import com.microsoft.playwright.options.AriaRole;

import Utilities.ExtentManager;
import io.qameta.allure.Step;

public class AddNewSettlementAccountPage {

	private final Page page;
	private final Properties prop;

	// Locators
	private final Locator settlementBtn;
	private final Locator setupBtn;
	private final Locator addBtn;
	private final Locator addSATxt;
	private final Locator plusBtn;
	private final Locator requiredErr;
	private final Locator SATxt;
	private final Locator STList;
	private final Locator STNDropdown;
	private final Locator breakdownToggleBtn;
	private final Locator ACHGroupField;
	private final Locator requiredErrForAllField;
	private final Locator nameErr;
	private final Locator ssubTypeErr;
	private final Locator achNameErr;
	private final Locator bankAccErr;
	private final Locator hoursErr;
	private final Locator minErr;
	private final Locator floatDurationErr;
	private final Locator routingNoErr;
	private final Locator standardCCErr;
	private final Locator netTypeErr;
	private final Locator achXferErr;
	private final Locator chargeBTErr;
	private final Locator achBGErr;
	private final Locator am_pm;
	private final Locator floatTxtbox;
	private final Locator standardCC;
	private final Locator routineNo;
	private final Locator sTypeDropdown;
	private final Locator addendaToggBtn;
	private final Locator SASuccessfulTxt;
	private final Locator STNDropdownUpdate;
	private final Locator SAErrorTxt;
	private final Locator addSABackBtn;


//constructor
	public AddNewSettlementAccountPage(Page page, Properties prop) {
		this.page = page;
		this.prop = prop;

		// Define locators
		this.settlementBtn = page.locator("//*[@class='menuLabel'][text()='Settlement']");
		this.setupBtn = page.locator("//*[@class='menuLabel'][text()='Settlement Setup']");
		this.plusBtn = page.locator("//button[@title='Add']");
		this.sTypeDropdown = page.locator("//*[@formcontrolname='SettlementTypeEnumId']");
		this.SATxt = page.locator("//div[contains(@class,'sectionContainer')]");
		this.addSATxt = page.locator("//div[@class='appNameContainer']/span");
		this.addBtn = page.locator("//*[@class='mdc-button__label'][normalize-space()='ADD']");
		this.requiredErr = page.locator("//span[text()='required']");
		this.STList = page.locator("//div[@role='listbox']//mat-option");
		this.STNDropdown = page.locator("//*[@formgroupname='ParentId']//mat-label");
		this.STNDropdownUpdate = page.locator("//input[@formcontrolname='inputControl']");
		this.breakdownToggleBtn = page.getByRole(AriaRole.SWITCH,
				new Page.GetByRoleOptions().setName("Transaction Type Breakdown (Y/N)"));
		this.ACHGroupField = page.locator("//mat-select[@formcontrolname='ACHBatchGroupEnumId']");
		this.requiredErrForAllField = page.locator("//span[contains(normalize-space(),'required')]");
		this.nameErr = page.locator("//mat-error[@id='mat-mdc-error-61']");
		this.ssubTypeErr = page.locator("//mat-error[@id='mat-mdc-error-74']");
		this.achNameErr = page.locator("//mat-error[@id='mat-mdc-error-62']");
		this.hoursErr = page.locator("//mat-error[@id='mat-mdc-error-63']");
		this.minErr = page.locator("//mat-error[@id='mat-mdc-error-64']");
		this.floatDurationErr = page.locator("//mat-error[@id='mat-mdc-error-65']");
		this.bankAccErr = page.locator("//mat-error[@id='mat-mdc-error-66']");
		this.routingNoErr = page.locator("//mat-error[@id='mat-mdc-error-67']");
		this.standardCCErr = page.locator("//mat-error[@id='mat-mdc-error-68']");
		this.netTypeErr = page.locator("//mat-error[@id='mat-mdc-error-69']");
		this.achXferErr = page.locator("//mat-error[@id='mat-mdc-error-70']");
		this.chargeBTErr = page.locator("//mat-error[@id='mat-mdc-error-71']");
		this.achBGErr = page.locator("//mat-error[@id='mat-mdc-error-73']");
		this.am_pm = page.locator("//mat-select[@formcontrolname='format']");
		this.floatTxtbox = page.locator("//mat-label[contains(text(),'Float Duration')]");
		this.standardCC = page.locator("//*[@formcontrolname='StandardClassCodeEnumId']");
		this.routineNo = page.locator("//mat-label[text()='Routing Number']"); 
		this.addendaToggBtn=page.getByRole(AriaRole.SWITCH,
				new Page.GetByRoleOptions().setName("Transaction In Addenda Record (Y/N)"));
	    this.SASuccessfulTxt=page.locator("//div[@class='simple-notification-wrapper bottom right']//div//div//div[2]");
	    this.SAErrorTxt=page.locator("//div[@class='simple-notification-wrapper bottom right']//div//div//div[1]");
	    this.addSABackBtn=page.locator("//button[@title='close']");
	    
	}
	
	private void logInfo(String message) {
		if (ExtentManager.getTest() != null) {
			ExtentManager.getTest().log(Status.INFO, message);
		}
	}

	@Step("Click on Settlement button")
	public void clickOnSettlementBtn() {
	    logInfo("Clicking on Settlement button");
	    settlementBtn.click();
	}

	@Step("Click on Settlement Setup button")
	public void clickOnSettlementSetupBtn() {
	    logInfo("Clicking on Settlement Setup button");
	    page.waitForNavigation(() -> setupBtn.click());
	}

	@Step("Click on Plus button")
	public void clickOnPlusBtn() {
	    logInfo("Clicking on Plus button");
	    page.waitForNavigation(() -> plusBtn.click());
	}

	@Step("Click on Add button")
	public void clickOnAddBtn() {
	    logInfo("Clicking on Add button");
	    addBtn.click();
	}

	@Step("Click on Settlement Type combo")
	public void clickOnSettlementTypeCombo() {
	    logInfo("Clicking on Settlement Type combo");
	    sTypeDropdown.click();
	}

	@Step("Click on Settlement SubType combo")
	public void clickOnSettlementSubTypeCombo() {
	    logInfo("Clicking on Settlement SubType combo");
	    STNDropdown.click();
	}

	@Step("Select Settlement SubType combo option: {subtype}")
	public void selectSettlementSubTypeComboOption(String subtype) {
	    logInfo("Selecting Settlement SubType combo option: " + subtype);
	    STNDropdownUpdate.click();
	    page.waitForTimeout(1000);
	    page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(subtype)).click();
	}

	@Step("Get first Settlement SubType combo option")
	public void getFirstSettlementSubTypeComboOption() {
	    logInfo("Fetching first Settlement SubType combo option");
	    STList.first().textContent();
	}

	@Step("Get all Settlement Types")
	public List<Locator> getAllSettlementTypes() {
	    logInfo("Fetching all Settlement Types from combo");
	    STList.first().waitFor(new Locator.WaitForOptions().setTimeout(3000));
	    return STList.all();
	}

	@Step("Click on Addenda toggle button")
	public void clickOnAddendaToggleBtn() {
	    logInfo("Clicking on Addenda toggle button to ensure it is enabled");
	    ensureToggleState(addendaToggBtn, "true");
	}

	@Step("Click on Breakdown toggle button")
	public void clickOnBreakdownToggleBtn() {
	    logInfo("Clicking on Breakdown toggle button to ensure it is enabled");
	    ensureToggleState(breakdownToggleBtn, "true");
	}

	@Step("Ensure toggle state is {expectedState}")
	public void ensureToggleState(Locator toggleBtn, String expectedState) {
	    logInfo("Ensuring toggle state is '" + expectedState + "' for toggle: " + toggleBtn);
	    if(toggleBtn.isVisible()) {
	    assertTrue(toggleBtn.isVisible(), "Toggle button is not visible");

	    String currentState = toggleBtn.getAttribute("aria-checked");
	    if (!expectedState.equalsIgnoreCase(currentState)) {
	        logInfo("Current toggle state '" + currentState + "' does not match expected. Clicking toggle.");
	        toggleBtn.click();
	        waitForToggleState(toggleBtn, expectedState);
	    } else {
	        logInfo("Toggle already in expected state: " + expectedState);
	    }
	    }
	}

	@Step("Wait for toggle to reach state {expectedState}")
	public void waitForToggleState(Locator toggleBtn, String expectedState) {
	    logInfo("Waiting for toggle to reach state: " + expectedState);
	    if(toggleBtn.isVisible()) {
	    int retries = 0;
	    while (retries++ < 5) {
	        String currentState = toggleBtn.getAttribute("aria-checked");
	        if (expectedState.equalsIgnoreCase(currentState)) {
	            logInfo("Toggle reached expected state: " + expectedState);
	            return;
	        }
	        page.waitForTimeout(500);
	    }
	    
	    logInfo("Toggle did not reach expected state within timeout: " + expectedState);
	    fail("Toggle did not reach expected state: " + expectedState);
	}
	}

	@Step("Set Name: {name}")
	public void setName(String name) {
	    logInfo("Setting Name field to: " + name);
	    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Name").setExact(true)).fill(name);
	}

	@Step("Set ACH Name: {achName}")
	public void setACHName(String achName) {
	    logInfo("Setting ACH Name field to: " + achName);
	    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("ACH Name")).click();
	    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("ACH Name")).fill(achName);
	}

	@Step("Set Hour, Minutes, AM/PM: {hours}:{minutes} {AM_PM}")
	public void setHourMinutesAMFields(String hours, String minutes, String AM_PM) {
	    logInfo("Setting Cut Off Time to: " + hours + ":" + minutes + " " + AM_PM);
	    page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Cut Off Hour")).first().locator("span").click();
	    page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(hours).setExact(true)).click();
	    page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Cut Off Minute")).first().locator("span").click();
	    page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(minutes).setExact(true)).click();
	    am_pm.click();
	    page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(AM_PM)).click();
	}

	@Step("Enter Float Duration: {floatDuration}")
	public void enterFloatDuration(String floatDuration) {
	    logInfo("Entering Float Duration: " + floatDuration);
//	    floatTxtbox.click();
	    page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Float Duration")).first().locator("span").click();
	    page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(floatDuration)).locator("span").click();
	}

	@Step("Enter Bank Account: {accNumber}")
	public void enterBankAccount(String accNumber) {
	    logInfo("Entering Bank Account number: " + accNumber);
	    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Bank Account")).click();
	    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Bank Account")).fill(accNumber);
	}

	@Step("Enter Routine Number: {routineNumber}")
	public void enterRoutineNumber(String routineNumber) {
	    logInfo("Entering Routine Number: " + routineNumber);
	    routineNo.click();
	    routineNo.fill(routineNumber);
	}

	@Step("Select Standard Class Code: {standardClassCode}")
	public void selectStandardClassCode(String standardClassCode) {
	    logInfo("Selecting Standard Class Code: " + standardClassCode);
	    page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Standard Class Code")).first().locator("span").click();
	    page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(standardClassCode)).locator("span").click();
	}

	@Step("Select Net Type: {netType}")
	public void selectNetType(String netType) {
	    logInfo("Selecting Net Type: " + netType);
	    page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Net Type").setExact(true)).locator("span").click();
	    page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(netType).setExact(true)).click();
	}

	@Step("Select ACH Transfer Time: {time}")
	public void selectACHXferTime(String time) {
	    logInfo("Selecting ACH Transfer Time: " + time);
	    page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("ACHXfer Time").setExact(true)).locator("span").click();
	    page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(time).setExact(true)).click();
	}

	@Step("Select Charge Back Type: {chargeBT}")
	public void selectChargeBackType(String chargeBT) {
	    logInfo("Selecting Charge Back Type: " + chargeBT);
	    page.locator("app-settlement-account-add form div").filter(new Locator.FilterOptions().setHasText("Charge Back Type")).nth(3).click();
	    page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(chargeBT)).locator("span").click();
	}

	@Step("Select ACH Batch Group: {achBatchGroup}")
	public void selectACHBatchGroup(String achBatchGroup) {
	    logInfo("Selecting ACH Batch Group: " + achBatchGroup);
	    page.locator("app-settlement-account-add form div").filter(new Locator.FilterOptions().setHasText("ACH Batch Group")).nth(3).click();
	    page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(achBatchGroup).setExact(true)).click();
	}

	// verify methods with logging

	@Step("Validate Settlement Account page is displayed")
	public void validateSAPage() {
	    logInfo("Validating Settlement Account page is displayed");
	    assertTrue(SATxt.isVisible(),
	            "Settlement account page validation failed: Settlement Account page is not displayed");
	}

	@Step("Validate Add Settlement Account page is displayed")
	public void validateAddSAPage() {
	    logInfo("Validating Add Settlement Account page is displayed");
	    assertTrue(addSATxt.isVisible(), "Add Settlement account page is not displayed");
	}

	@Step("Validate error on clicking Add button without selections")
	public void validateErrorOnClickOnAddbtn() {
	    logInfo("Validating error is shown when Add button clicked without selections");
	    assertTrue(requiredErr.first().isVisible(),
	            "Error message not displayed for clicking on add button without any selection");
	}

	@Step("Verify toggle and ACH group visible for 'Retailer Daily Sweep'")
	public void verifyToggleAndACHGroupVisibleForRetailerDailySweep() {
	    logInfo("Verifying toggle and ACH group visible for 'Retailer Daily Sweep'");
	    breakdownToggleBtn.waitFor(new Locator.WaitForOptions().setTimeout(5000));
	    assertTrue(breakdownToggleBtn.isVisible(), "Breakdown toggle is not visible for 'Retailer Daily Sweep'");

	    ACHGroupField.waitFor(new Locator.WaitForOptions().setTimeout(5000));
	    assertTrue(ACHGroupField.isVisible(), "ACH Group field is not visible for 'Retailer Daily Sweep'");
	}

	@Step("Iterate over each Settlement Type and validate selection: {typeToSelect}")
	public void iterateOverEachSettlementTypeAndValidate(String typeToSelect) {
	    logInfo("Iterating over Settlement Types to validate selection: " + typeToSelect);
	    for (Locator ty : getAllSettlementTypes()) {
	        String sType = ty.locator("span").innerText().trim();
	        if (sType.equalsIgnoreCase(typeToSelect)) {
	            logInfo("Found Settlement Type: " + sType + ", selecting...");
	            ty.click();
	            STNDropdown.waitFor(new Locator.WaitForOptions().setTimeout(5000));
	            String dropdownValue = STNDropdown.innerText().trim().toLowerCase();
	            switch (sType.toLowerCase()) {
	                case "biller payouts":
	                    assertEquals("biller", dropdownValue, "Expected 'biller' label for 'Biller Payouts'");
	                    break;
	                case "retailer cash pull sweep":
	                    assertEquals("retailer", dropdownValue, "Expected 'retailer' label for 'Retailer Cash Pull Sweep'");
	                    break;
	                case "retailer daily sweep":
	                    assertEquals("retailer", dropdownValue, "Expected 'retailer' label for 'Retailer Daily Sweep'");
	                    verifyToggleAndACHGroupVisibleForRetailerDailySweep();
	                    break;
	                default:
	                    fail("Unknown settlement type: " + sType);
	            }
	            logInfo("Settlement Type '" + sType + "' validation passed");
	            break; // exit loop after finding the match
	        }
	    }
	}

	@Step("Validate Settlement Type options")
	public void validateSTOptions() {
	    logInfo("Validating Settlement Type options");
	    List<String> sTypesFromUI = new ArrayList<>();
	    for (Locator type : getAllSettlementTypes()) {
	        sTypesFromUI.add(type.textContent().trim());
	    }

	    List<String> expectedTypes = new ArrayList<>(
	            Arrays.asList("Biller Payouts", "Retailer Cash Pull Sweep", "Retailer Daily Sweep"));
	    assertEquals(sTypesFromUI, expectedTypes, "Settlement type options do not match expected values.\nExpected: "
	            + expectedTypes + "\nActual: " + sTypesFromUI);
	}

	@Step("Validate Settlement SubType selection")
	public void validateSettlementSubTypeSelection() {
	    logInfo("Validating Settlement SubType selection for errors");
	    if (ssubTypeErr.isVisible()) {
	        String errorMsg = "Retailer/Biller doesn't accept value and error message displayed as: "
	                + ssubTypeErr.locator("span").textContent();
	        assertFalse(true, errorMsg);
	    } else {
	        assertFalse(false, "No error message is displayed");
	    }
	}

	@Step("Validate Name character limit")
	public void validateNameLimit() {
	    logInfo("Validating Name character limit display");
	    Locator limitText = page.getByText("30/30");
	    try {
	        limitText.waitFor(new Locator.WaitForOptions().setTimeout(5000));
	    } catch (TimeoutError e) {
	        fail("The name limit text '30/30' did not appear within 5 seconds");
	    }
	    assertTrue(limitText.isVisible(), "Exceeds the maximum limit(30 Characters) of name field");
	}

	@Step("Validate error for existing Name")
	public void validateErrorDisplayedForExistingName() {
	    logInfo("Validating error message for existing Name");
	    assertTrue(nameErr.isVisible(), "Error message not displayed for existing name");
	}

	@Step("Validate no error displayed for valid Name")
	public void validateNoErrorDisplayedForValidName() {
	    logInfo("Validating no error message displayed for valid Name");
	    if (nameErr.isVisible()) {
	        String errorMsg = "Error message displayed for entered name as: " + nameErr.locator("span").textContent();
	        assertFalse(true, errorMsg);
	    } else {
	        assertFalse(false, "No error message is displayed");
	    }
	}

	@Step("Validate ACH Name character limit and no error")
	public void validateACHNameLimitAndNoErrorDisplayed() {
	    logInfo("Validating ACH Name character limit and checking for no error");
	    assertTrue(page.getByText("16/16").isVisible(), "Exceeds the maximum limit(16 Characters) of ACH name field");
	    if (achNameErr.isVisible()) {
	        String errorMsg = "Error message displayed for entered ACH name as: "
	                + achNameErr.locator("span").textContent();
	        assertFalse(true, errorMsg);
	    } else {
	        assertFalse(false, "No error message is displayed");
	    }
	}

	@Step("Validate no error displayed for valid Hours and Minutes")
	public void validateNoErrorDisplayedForValidHoursMinutes() {
	    logInfo("Validating no error displayed for valid Hours");
	    if (hoursErr.isVisible()) {
	        String errorMsg = "Error message displayed for selected hours as: "
	                + hoursErr.locator("span").textContent();
	        assertFalse(true, errorMsg);
	    } else {
	        assertFalse(false, "No error message is displayed");
	    }

	    logInfo("Validating no error displayed for valid Minutes");
	    if (minErr.isVisible()) {
	        String errorMsg = "Error message displayed for selected minutes as: "
	                + minErr.locator("span").textContent();
	        assertFalse(true, errorMsg);
	    } else {
	        assertFalse(false, "No error message is displayed");
	    }
	}

	@Step("Validate no error for valid Float Duration")
	public void validateNoErrorDisplayedForValidFloatDuration() {
	    logInfo("Validating no error displayed for valid Float Duration");
	    if (floatDurationErr.isVisible()) {
	        String errorMsg = "Error message displayed for entered float duration as: "
	                + floatDurationErr.locator("span").textContent();
	        assertFalse(true, errorMsg);
	    } else {
	        assertFalse(false, "No error message is displayed");
	    }
	}

	@Step("Validate Bank Account character limit and no error")
	public void validateBankAccNoLimitAndNoErrorDisplayed() {
	    logInfo("Validating Bank Account character limit and no error");
	    assertTrue(page.getByText("17/17").isVisible(),
	            "Exceeds the maximum limit(17 Characters) of bank account field");
	    if (bankAccErr.isVisible()) {
	        String errorMsg = "Error message displayed for entered bank account as: "
	                + bankAccErr.locator("span").textContent();
	        assertFalse(true, errorMsg);
	    } else {
	        assertFalse(false, "No error message is displayed");
	    }
	}

	@Step("Validate Routine Number character limit and no error")
	public void validateRoutineNoNoLimitAndNoErrorDisplayed() {
	    logInfo("Validating Routine Number character limit and no error");
	    assertTrue(page.getByText("9/9").isVisible(),
	            "Exceeds the maximum limit(9 Characters) of routine number field");
	    if (routingNoErr.isVisible()) {
	        String errorMsg = "Error message displayed for entered routine number as: "
	                + routingNoErr.locator("span").textContent();
	        assertFalse(true, errorMsg);
	    } else {
	        assertFalse(false, "No error message is displayed");
	    }
	}

	@Step("Validate no error for valid Standard Class Code")
	public void validateNoErrorDisplayedForValidStandardCC() {
	    logInfo("Validating no error displayed for valid Standard Class Code");
	    if (standardCCErr.isVisible()) {
	        String errorMsg = "Error message displayed for entered standard class code as: "
	                + standardCCErr.locator("span").textContent();
	        assertFalse(true, errorMsg);
	    } else {
	        assertFalse(false, "No error message is displayed");
	    }
	}

	@Step("Validate no error for valid Net Type")
	public void validateNoErrorDisplayedForNetType() {
	    logInfo("Validating no error displayed for valid Net Type");
	    if (netTypeErr.isVisible()) {
	        String errorMsg = "Error message displayed for entered net type as: "
	                + netTypeErr.locator("span").textContent();
	        assertFalse(true, errorMsg);
	    } else {
	        assertFalse(false, "No error message is displayed");
	    }
	}

	@Step("Validate no error for valid ACH Xfer Time")
	public void validateNoErrorDisplayedForACHXferTime() {
	    logInfo("Validating no error displayed for valid ACH Xfer Time");
	    if (achXferErr.isVisible()) {
	        String errorMsg = "Error message displayed for selected ACH xfer time as: "
	                + achXferErr.locator("span").textContent();
	        assertFalse(true, errorMsg);
	    } else {
	        assertFalse(false, "No error message is displayed");
	    }
	}

	@Step("Validate no error for Charge Back Type")
	public void validateNoErrorDisplayedForChargeBackType() {
	    logInfo("Validating no error displayed for valid Charge Back Type");
	    if (chargeBTErr.isVisible()) {
	        String errorMsg = "Error message displayed for selected charge back type as: "
	                + chargeBTErr.locator("span").textContent();
	        assertFalse(true, errorMsg);
	    } else {
	        assertFalse(false, "No error message is displayed");
	    }
	}

	@Step("Validate no error for ACH Batch Group")
	public void validateNoErrorDisplayedForACHBatchGroup() {
	    logInfo("Validating no error displayed for valid ACH Batch Group");
	    if (achBGErr.isVisible()) {
	        String errorMsg = "Error message displayed for selected ACH batch group as: "
	                + achBGErr.locator("span").textContent();
	        assertFalse(true, errorMsg);
	    } else {
	        assertFalse(false, "No error message is displayed");
	    }
	}

	@Step("Validate Addenda toggle is enabled")
	public void validateAddendaToggBtn() {
	    logInfo("Validating Addenda toggle is enabled");
	    String isChecked = addendaToggBtn.getAttribute("aria-checked");
	    assertTrue("true".equalsIgnoreCase(isChecked), "Transaction is not enabled in addenda record (aria-checked=" + isChecked + ")");
	}
	
	@Step("Check visibility of breakdown toggle button")
	public boolean checkVisibilityOfBreadkdownToggleBtn() {
		return breakdownToggleBtn.isVisible();
	}

	@Step("Validate Breakdown toggle is enabled")
	public void validateBreakdownToggBtn() {
	    logInfo("Validating Breakdown toggle is enabled");
	    String isChecked = breakdownToggleBtn.getAttribute("aria-checked");
	    assertTrue("true".equalsIgnoreCase(isChecked), "Transaction is not enabled in breakdown record (aria-checked=" + isChecked + ")");
	}

	@Step("Validate Settlement Account added success message")
	public void validateSAccMessage() {
		page.waitForTimeout(3000);
	    boolean isSuccessVisible = SASuccessfulTxt.isVisible(new Locator.IsVisibleOptions().setTimeout(3000));
	    boolean isErrorVisible = SAErrorTxt.isVisible(new Locator.IsVisibleOptions().setTimeout(3000));

	    if (isSuccessVisible) {
	        String actualMessage = SASuccessfulTxt.textContent().trim();
	        assertEquals(actualMessage, "Added successfully!", "Settlement Account creation failed. Found message: " + actualMessage);
	        logInfo("Success message validated: " + actualMessage);
	    } else if (isErrorVisible) {
	        String errorText = SAErrorTxt.textContent().trim();
	        logInfo("Account already exist. Error message found: " + errorText);
	        assertEquals(errorText, "Settlement already exists", "Unexpected error message: " + errorText);
	    } else {
	        throw new AssertionError("Neither success nor error message appeared after update operation.");
	    }
	}
}
