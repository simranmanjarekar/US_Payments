package TestSuite;

import org.testng.annotations.Test;

import BaseTest.BaseClass;
import io.qameta.allure.Description;

public class InfiniteScrolling extends BaseClass{
	@Test(priority = 0)
    @Description("Navigate to the USPayments URL and verify that the login page is displayed.")
    public void navigateToUSPaymentUrlTest() {
        lp.navigateToUrl();
        lp.validateLoginPage();
    }

    @Test(priority = 1)
    @Description("Login to the application using valid credentials and validate the dashboard is visible.")
    public void loginTest() {
        lp.login();
        lp.validateDashboardPage();
    }

    @Test(priority = 2)
    @Description("Navigate to the Settlement Account Setup page and scroll to load all available records using infinite scrolling.")
    public void scrollSettlementAccList() {
        sa.clickOnSettlementBtn();
        sa.clickOnSettlementSetupBtn();
        is.scrollToLoadAllRecords();
    }

    @Test(priority = 3)
    @Description("Verify that no duplicate records appear in the settlement account list after infinite scrolling.")
    public void verifyNoDupicateRecordsPresentTest() {
        is.verifyDuplicateRecords();
    }

    @Test(priority = 4)
    @Description("Ensure no gaps or missing data occur while scrolling through the account list.")
    public void verifyNoGapsInScrollingTest() {
        is.verifyNoGapsInScrolling();
    }

    @Test(priority = 5)
    @Description("Apply a settlement type filter (e.g., 'Retailer Cash Pull Sweep') and verify the filtered results.")
    public void applySearchFilterTest() {
        is.applyFilter("Retailer Cash Pull Sweep");
    }

    @Test(priority = 6)
    @Description("Scroll through the filtered results and validate that infinite scrolling works with filters applied.")
    public void scrollFilteredResultsTest() {
        is.scrollFilteredResults();
    }

    @Test(priority = 7)
    @Description("Clear applied filters and validate that the original settlement account list is restored.")
    public void clearFilterAndVerifyResetTest() {
        ss.clickOnResetButton();
        ss.validateResetFilter();
    }

    @Test(priority = 8)
    @Description("Verify that a loading spinner appears during data fetching while scrolling.")
    public void verifySpinnerTest() {
        is.checkSpinner();
    }

    @Test(priority = 9)
    @Description("Attempt to scroll beyond the last record and ensure no additional/fake records are loaded.")
    public void scrollBeyondLastRecordTest() {
        is.scrollBeyondLastRecord();
    }

    @Test(priority = 10)
    @Description("Use JavaScript to quickly scroll to the bottom of the page and ensure scrolling is handled correctly.")
    public void quickScrollToBottomTest() {
        is.quickScrollUsingJS();
    }

    @Test(priority = 11)
    @Description("Track performance metrics using timestamps to measure data load time during infinite scrolling.")
    public void trackPerformanceUsingTimestampsTest() {
        is.performanceCheck();
    }
}

