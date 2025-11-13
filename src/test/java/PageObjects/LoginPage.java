package PageObjects;

import static org.testng.Assert.assertTrue;

import java.util.Properties;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;

import BaseTest.BaseClass;
import Utilities.ExtentManager;
import io.qameta.allure.Step;

public class LoginPage {
	private final Page page;
    private final Properties prop;
    
  //Locators
    private final Locator emailTbx;
    private final Locator passwordTbx;
    private final Locator loginBtn;
    private final Locator sideBar;

//constructor
public LoginPage(Page page, Properties prop) {
	this.page = page;
    this.prop = prop;
    
 // Define locators
    this.emailTbx = page.locator("input[formcontrolname='email']");
    this.passwordTbx = page.locator("input[formcontrolname='password']");
    this.loginBtn = page.locator("//div[@class='btn-label']");
    this.sideBar=page.locator("//*[@class='root-menu']");
    
}

private void logInfo(String message) {
	if (ExtentManager.getTest() != null) {
		ExtentManager.getTest().log(Status.INFO, message);
	}
}

@Step("Navigating to given URL")
public void navigateToUrl() {
    logInfo("Navigating to URL: " + prop.getProperty("url"));
    page.navigate(prop.getProperty("url"), new Page.NavigateOptions().setTimeout(90000));
    page.waitForLoadState(LoadState.NETWORKIDLE);
}

@Step("Entering email")
public void enterEmail() {
    logInfo("Entering email: " + prop.getProperty("email"));
    emailTbx.fill(prop.getProperty("email"));
}

@Step("Entering password")
public void enterPassword() {
    logInfo("Entering password: [HIDDEN]");
    passwordTbx.fill(prop.getProperty("password"));
}

@Step("Clicking on login button")
public void clickLogin() {
    logInfo("Clicking on login button");
    page.waitForNavigation(() -> {
        loginBtn.click();
    });
}

@Step("Performing login")
public void login() {
    logInfo("Performing login with provided credentials");
    enterEmail();
    enterPassword();
    clickLogin();
}

@Step("Validating login page is displayed")
public void validateLoginPage() {
    logInfo("Validating that login page is displayed");
    assertTrue(emailTbx.isVisible(), "Navigate URL validation failed: Login page is not displayed");
}

@Step("Validating dashboard page is displayed")
public void validateDashboardPage() {
    logInfo("Validating that dashboard page is displayed");
    sideBar.waitFor(new Locator.WaitForOptions().setTimeout(10000));
    assertTrue(sideBar.isVisible(), "Login validation failed: Dashboard is not visible");
}
}
