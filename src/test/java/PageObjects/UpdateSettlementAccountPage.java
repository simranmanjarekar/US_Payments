package PageObjects;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.util.Properties;

import com.aventstack.extentreports.Status;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import Utilities.ExtentManager;
import io.qameta.allure.Step;

public class UpdateSettlementAccountPage {
	private final Page page;
	private final Properties prop;
	
	//Locators
    private final Locator editSATxt;
    private final Locator sTypeDropdown;
    private final Locator SASuccessfulTxt;
    private final Locator STNDropdown;
    private final Locator hour;
    private final Locator selectHour_min;
    private final Locator min;
    private final Locator am_pm;
    private final Locator standardCC;
    private final Locator netTypes;
    private final Locator ACHXfer;
    private final Locator chargeBT;
    private final Locator ACHBatchG;
    private final Locator update;
    private final Locator subTypeTxt;
    private final Locator SAErrorTxt;
    
//constructor
public UpdateSettlementAccountPage(Page page, Properties prop) {
	this.page = page;
    this.prop = prop;
    
 // Define locators
    this.editSATxt = page.locator("//div[@class='appNameContainer']/span");
    this.sTypeDropdown = page.locator("//*[@formcontrolname='SettlementTypeEnumId']");
    this.SASuccessfulTxt=page.locator("//div[@class='simple-notification-wrapper bottom right']//div//div//div[2]");
    this.SAErrorTxt=page.locator("//div[@class='simple-notification-wrapper bottom right']//div//div//div[1]");
    this.STNDropdown = page.locator("//input[@formcontrolname='inputControl']");
    this.hour=page.locator("//mat-select[@formcontrolname='CutOffHour']");
    this.min=page.locator("//mat-select[@formcontrolname='CutOffMinute']");
    this.selectHour_min=page.locator("//div[@class='cdk-overlay-container']//mat-option");
    this.am_pm = page.locator("//mat-select[@formcontrolname='format']");
    this.standardCC=page.locator("//mat-select[@formcontrolname='StandardClassCodeEnumId']");
    this.netTypes=page.locator("//mat-select[@formcontrolname='NetTypeEnumId']");
    this.ACHXfer=page.locator("//mat-select[@formcontrolname='ACHXferTimeEnumId']");
    this.chargeBT=page.locator("//mat-select[@formcontrolname='ChargeBackTypeEnumId']");
    this.ACHBatchG=page.locator("//mat-select[@formcontrolname='ACHBatchGroupEnumId']");
    this.update=page.locator("//span[@class='mdc-button__label'][normalize-space()='UPDATE']"); 
    this.subTypeTxt=page.locator("//*[@formgroupname='ParentId']//mat-label");
}

private void logInfo(String message) {
	if (ExtentManager.getTest() != null) {
		ExtentManager.getTest().log(Status.INFO, message);
	}
}

public String subType() {
	System.out.println("type:"+subTypeTxt.innerText().trim());
	return subTypeTxt.innerText().trim();
}

@Step("Click on edit button for update operation")
public void clickOnEdit() {
    logInfo("Clicking on Edit button");
    page.getByTitle("Edit").first().click();
}

@Step("Visibility of edit settlement account page")
public void visibilityOfEditSAPage() {
    logInfo("Checking visibility of Edit Settlement Account page");
    assertTrue(editSATxt.isVisible(), "Edit settlement account page is not displayed");
}

@Step("Verify settlement type dropdown status")
public void verifySettlementTypeDrodown() {
    logInfo("Verifying settlement type dropdown status");
    String status = sTypeDropdown.getAttribute("aria-disabled");
    assertTrue("true".equalsIgnoreCase(status), "Settlement type dropdown is enabled on edit settlement account page");
}

@Step("Click on update button")
public void clickOnUpdateBtn() {
    logInfo("Clicking on Update button");
    update.click();
    // page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("UPDATE").setExact(true)).click();
}

@Step("Enter float duration")
public void enterFloatDuration(String floatDuration) {
    logInfo("Entering float duration: " + floatDuration);
   // page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Float Duration")).fill(floatDuration);
    page.getByRole(AriaRole.COMBOBOX, new Page.GetByRoleOptions().setName("Float Duration")).locator("span").first().click();
    page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(floatDuration)).locator("span").click();
}

// Verify methods
@Step("Validate update settlement account operation message")
public void validateUpdateSAccMessage() {
	page.waitForTimeout(3000);
    boolean isSuccessVisible = SASuccessfulTxt.isVisible(new Locator.IsVisibleOptions().setTimeout(3000));
    boolean isErrorVisible = SAErrorTxt.isVisible(new Locator.IsVisibleOptions().setTimeout(3000));

    if (isSuccessVisible) {
        String actualMessage = SASuccessfulTxt.textContent().trim();
        assertEquals(actualMessage, "Updated successfully!", "Expected success message not found. Found: " + actualMessage);
        logInfo("Success message validated: " + actualMessage);
    } else if (isErrorVisible) {
        String errorText = SAErrorTxt.textContent().trim();
        logInfo("Account already exist. Error message found: " + errorText);
        assertEquals(errorText, "Settlement Account for Retailer with same type already exists.", "Unexpected error message: " + errorText);
    } else {
        throw new AssertionError("Neither success nor error message appeared after update operation.");
    }
}

@Step("Control+A")
public void deselectBiller_Retailer() {
    logInfo("Deselecting Biller/Retailer selection (Control + A, Backspace)");
    STNDropdown.click();
    page.keyboard().press("Control+a");
    page.keyboard().press("Backspace");
}

@Step("Set hours, minutes and AM/PM fields")
public void setHourMinutesAMFields(String hours, String minutes, String AM_PM) {
    logInfo(String.format("Setting time fields: %s:%s %s", hours, minutes, AM_PM));
    hour.click();
    page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(hours).setExact(true)).click();
    min.click();
    page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(minutes).setExact(true)).click();
    am_pm.click();
    page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(AM_PM)).click();
}

@Step("Select standard class code")
public void selectStandardClassCode(String standardClassCode) {
    logInfo("Selecting standard class code: " + standardClassCode);
    standardCC.click();
    page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(standardClassCode)).locator("span").click();
}

@Step("Select net type")
public void selectNetType(String netType) {
    logInfo("Selecting Net Type: " + netType);
    netTypes.click();
    page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(netType).setExact(true)).click();
}

@Step("Select ACH xfer time")
public void selectACHXferTime(String time) {
    logInfo("Selecting ACH Transfer Time: " + time);
    ACHXfer.click();
    page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(time).setExact(true)).click();
}

@Step("Select charge back type")
public void selectChargeBackType(String chargeBT) {
    logInfo("Selecting Charge Back Type: " + chargeBT);
    this.chargeBT.click();
    page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(chargeBT)).locator("span").click();
}

@Step("Select ACH batch group")
public void selectACHBatchGroup(String achBatchGroup) {
    logInfo("Selecting ACH Batch Group: " + achBatchGroup);
    if(ACHBatchG.isVisible()) {
    ACHBatchG.click();
    page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName(achBatchGroup).setExact(true)).click();
}
}

}
