
package Utilities;

import java.awt.Desktop;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Properties;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import BaseTest.BaseClass;

public class ExtentUtility implements ITestListener {

	public ExtentSparkReporter reporter;
	public static ExtentReports report;
	String rName;
	String time;
	public ExtentTest test;
	FileReader file;
	Properties prop;

	@Override
	public void onStart(ITestContext context) {
		if (report == null) {
			time = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
			rName = "ExtentReport_" + time + ".html";
			reporter = new ExtentSparkReporter(
					System.getProperty("user.dir") + File.separator + "Reports" + File.separator + rName);
			report = new ExtentReports();
			report.attachReporter(reporter);
			reporter.config().setDocumentTitle(context.getClass() + "Report");
			reporter.config().setReportName(rName);
			reporter.config().setTheme(Theme.STANDARD);
			report.setSystemInfo("Company name", "Dectree infotech private limited");
			report.setSystemInfo("Project name", "US Payments");
			BaseClass.readConfigPropertyFilePath();
			prop = BaseClass.prop;
			if (prop.getProperty("execution").trim().toLowerCase().equals("remote")) {
				String os = context.getCurrentXmlTest().getParameter("OS");
				report.setSystemInfo("OS", os);
				String br = context.getCurrentXmlTest().getParameter("Browser");
				report.setSystemInfo("Browser", br);
			}
			if (prop.getProperty("execution").trim().toLowerCase().equals("local")) {
				report.setSystemInfo("OS", prop.getProperty("os"));
				report.setSystemInfo("Browser", prop.getProperty("browser"));
			}
			report.setSystemInfo("User", System.getProperty("user.name"));
		}
	}

	@Override
	public void onFinish(ITestContext context) {
		report.flush();
		try {
			Desktop.getDesktop().browse(
					new File(System.getProperty("user.dir") + File.separator + "Reports" + File.separator + rName)
							.toURI());
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSuccess(ITestResult result) {
//		test = ExtentUtility.report.createTest(result.getMethod().getMethodName());
//		ExtentManager.setTest(test);
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.PASS, result.getMethod().getMethodName() + " Passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
//		test = ExtentUtility.report.createTest(result.getMethod().getMethodName());
//		ExtentManager.setTest(test);
		test.assignCategory(result.getMethod().getGroups());

		// Log failure details
		test.log(Status.FAIL, result.getMethod().getMethodName() + " Failed");
		test.log(Status.INFO, result.getThrowable().getMessage());
		String path;
		try {
			path = BaseClass.captureScreen(result.getName());
			test.addScreenCaptureFromPath(path);
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

	@Override
	public void onTestStart(ITestResult result) {
		test = ExtentUtility.report.createTest(result.getMethod().getMethodName());
		ExtentManager.setTest(test);
	}
	
	@Override
	public void onTestSkipped(ITestResult result) {
//		test = ExtentUtility.report.createTest(result.getMethod().getMethodName());
//		ExtentManager.setTest(test);
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.SKIP, result.getMethod().getMethodName() + " Skipped");
		test.log(Status.INFO, result.getThrowable().getMessage());
	}

}
