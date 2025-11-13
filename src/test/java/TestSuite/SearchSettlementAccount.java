package TestSuite;

import org.testng.annotations.Test;

import BaseTest.BaseClass;
import PageObjects.LoginPage;
import PageObjects.SearchSettlementAccountPage;
import PageObjects.AddNewSettlementAccountPage;
import io.qameta.allure.Description;

public class SearchSettlementAccount extends BaseClass{
	
	@Test(priority = 0)
    @Description("Navigate to the US Payments login page and validate login functionality")
    public void navigateToUSPaymentUrlTest() {
        lp.navigateToUrl();
        lp.validateLoginPage();
    }

    @Test(priority = 1, dependsOnMethods = {"navigateToUSPaymentUrlTest"})
    @Description("Login with valid credentials and validate the dashboard page is displayed")
    public void loginTest() {
        lp.login();
        lp.validateDashboardPage();
    }

    @Test(priority = 2, dependsOnMethods = {"loginTest"})
    @Description("Navigate to the Settlement Account page and validate its visibility")
    public void SAPageVisibilityTest() {
        sa.clickOnSettlementBtn();
        sa.clickOnSettlementSetupBtn();
        sa.validateSAPage();
    }

    @Test(priority = 3, dependsOnMethods = {"SAPageVisibilityTest"})
    @Description("Validate that the search text box is visible on the page")
    public void searchTxtbxVisibilityTest() {
        ss.visibilityOfSearchTxtbx();
    }

    @Test(priority = 4, dependsOnMethods = {"searchTxtbxVisibilityTest"})
    @Description("Search for a full name and validate the searched name is returned")
    public void searchFullNameTest() {
        String nameToSearch = ss.getFirstName();
        ss.searchFullName(nameToSearch);
        String actualName = ss.getActualFirstName();
        ss.validateSearchedFullName(nameToSearch, actualName);
    }

    @Test(priority = 5, dependsOnMethods = {"searchTxtbxVisibilityTest"})
    @Description("Search for a partial name and validate that the partial name appears in results")
    public void searchPartialNameTest() {
        String partialName = String.valueOf(ss.getFirstName().charAt(0)) + String.valueOf(ss.getFirstName().charAt(1));
        ss.searchFullName(partialName);
        ss.validatePartialNameInResults(partialName);
    }

    @Test(priority = 6, dependsOnMethods = {"searchTxtbxVisibilityTest"})
    @Description("Search for the full ACH name and validate the search result")
    public void searchFullACHNameTest() {
        String nameToSearch = ss.getFirstACHName();
        ss.searchFullName(nameToSearch);
        String actualName = ss.getActualFirstACHName();
        ss.validateSearchedFullName(nameToSearch, actualName);
    }

    @Test(priority = 7, dependsOnMethods = {"searchTxtbxVisibilityTest"})
    @Description("Search for a partial ACH name and validate the search result")
    public void searchPartialACHNameTest() {
        String partialName = String.valueOf(ss.getFirstACHName().charAt(0)) + String.valueOf(ss.getFirstACHName().charAt(1));
        ss.searchFullName(partialName);
        ss.validatePartialACHNameInResults(partialName);
    }

    @Test(priority = 8, dependsOnMethods = {"searchTxtbxVisibilityTest"})
    @Description("Search for the account number and validate the search result")
    public void searchAccountNumberTest() {
        String nameToSearch = ss.getFirstAccNo();
        ss.searchFullName(nameToSearch);
        String actualName = ss.getActualFirstAccNo();
        ss.validateSearchedFullName(nameToSearch, actualName);
    }

    @Test(priority = 9, dependsOnMethods = {"searchTxtbxVisibilityTest"})
    @Description("Search for the routing number and validate the search result")
    public void searchRoutingNumberTest() {
        String nameToSearch = ss.getFirstRoutingNo();
        ss.searchFullName(nameToSearch);
        String actualName = ss.getActualFirstRoutingNo();
        ss.validateSearchedFullName(nameToSearch, actualName);
        ss.clickOnResetButton();
    }

    @Test(priority = 10)
    @Description("Click on the Settlement Type dropdown and validate the available options")
    public void validateSettlementTypeDropdown() {
        ss.clickOnSettlementTypes();
        ss.validateSettlementTypeDropdown();
    }

    @Test(priority = 11)
    @Description("Select 'All' from the Settlement Type dropdown and reset the filter")
    public void selectAll() {
        ss.selectSpecificType("All");
        ss.clickOnResetButton();
    }

    @Test(priority = 12)
    @Description("Select 'Biller Payouts' from the Settlement Type dropdown and reset the filter")
    public void selectBillerPayouts() {
        ss.selectSpecificType("Biller Payouts");
        ss.clickOnResetButton();
    }

    @Test(priority = 13)
    @Description("Select 'Retailer Cash Pull Sweep' from the Settlement Type dropdown and reset the filter")
    public void selectRCPS() {
        ss.selectSpecificType("Retailer Cash Pull Sweep");
        ss.clickOnResetButton();
    }

    @Test(priority = 14)
    @Description("Select 'Retailer Daily Sweep' from the Settlement Type dropdown and reset the filter")
    public void selectRDS() {
        ss.selectSpecificType("Retailer Daily Sweep");
        ss.clickOnResetButton();
    }

    @Test(priority = 15)
    @Description("Switch between multiple options in the Settlement Type dropdown and reset the filter each time")
    public void switchBetweenDropdownValues() throws InterruptedException {
        ss.clickOnSettlementTypes();
        ss.selectSpecificType("Retailer Daily Sweep");
        ss.clickOnResetButton();
        ss.clickOnSettlementTypes();
        ss.selectSpecificType("Retailer Cash Pull Sweep");
        ss.clickOnResetButton();
    }

    @Test(priority = 16)
    @Description("Verify that selecting a Settlement Type and searching together works correctly")
    public void verifyDropdownAndSearchTogether() {
        ss.selectSpecificTypeAndSearchText("Retailer Daily Sweep");
    }

    @Test(priority = 17)
    @Description("Verify that the filter reset button works and clears selected filters")
    public void verifyResetFilter() {
        ss.clickOnResetButton();
        ss.validateResetFilter();
    }
}