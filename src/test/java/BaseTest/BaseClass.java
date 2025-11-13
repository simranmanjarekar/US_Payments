package BaseTest;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Tracing;

import PageObjects.AddNewSettlementAccountPage;
import PageObjects.DeleteSettlementAccountPage;
import PageObjects.InfiniteScrollingPage;
import PageObjects.LoginPage;
import PageObjects.SearchSettlementAccountPage;
import PageObjects.AddNewSettlementAccountPage;
import PageObjects.UpdateSettlementAccountPage;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Properties;

import org.testng.annotations.AfterClass;

@Listeners(Utilities.ExtentUtility.class)
public class BaseClass {
	public Browser browser;
	public static Page page;
	BrowserContext context;
	FileReader file;
	ArrayList<String> arguments;
	Playwright playwright;
	public static Properties prop;
	protected LoginPage lp;
	protected AddNewSettlementAccountPage sa;
	protected SearchSettlementAccountPage ss;
	protected UpdateSettlementAccountPage us;
	protected DeleteSettlementAccountPage ds;
	protected InfiniteScrollingPage is;

	@Parameters("browser")
	@BeforeClass(alwaysRun = true)
	public void beforeClass(@Optional("chrome") String br) {
		playwright = Playwright.create();
		arguments = new ArrayList<>();
		arguments.add("--start-maximized");
		readConfigPropertyFilePath();
		if (prop.getProperty("execution").trim().toLowerCase().equals("remote")) {
			launchBrowser(br);
		}
		if (prop.getProperty("execution").trim().toLowerCase().equals("local")) {
			launchBrowser(prop.getProperty("browser"));
		}
		context = browser.newContext(new Browser.NewContextOptions().setViewportSize(null));
		context.tracing().start(new Tracing.StartOptions().setSnapshots(true).setScreenshots(true).setSources(true));
		page = context.newPage();

		lp = new LoginPage(page, prop);
		sa = new AddNewSettlementAccountPage(page, prop);
		ss = new SearchSettlementAccountPage(page, prop);
		us=new UpdateSettlementAccountPage(page, prop);
		ds=new DeleteSettlementAccountPage(page,prop);
		is=new InfiniteScrollingPage(page,prop);
	}

	@AfterClass(alwaysRun = true)
	public void tearDown() {
		if (context != null) {
			String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
			context.tracing().stop(new Tracing.StopOptions()
					.setPath(Paths.get("trace_" + getClass().getSimpleName() + "_" + timestamp + ".zip")));
			context.close();
		}

		if (browser != null) {
			browser.close();
		}

		if (playwright != null) {
			playwright.close();
		}
	}

	public static String captureScreen(String testName) throws IOException {
		String time = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
		String path = System.getProperty("user.dir") + File.separator + "Screenshots" + File.separator + testName + time
				+ ".jpg";
		page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(path)).setFullPage(true));
		return path;
	}

	public void launchBrowser(@Optional("chrome") String browser) {

		BrowserType.LaunchOptions options = new BrowserType.LaunchOptions()
				.setHeadless(Boolean.parseBoolean(prop.getProperty("headless"))).setArgs(arguments);
		switch (prop.getProperty("browser")) {
		case "chrome":
			options.setChannel("chrome");
			this.browser = playwright.chromium().launch(options);
			break;

		case "edge":
			options.setChannel("msedge");
			this.browser = playwright.chromium().launch(options);
			break;

		case "firefox":
			this.browser = playwright.firefox().launch(options);
			break;

		case "webkit":
			this.browser = playwright.webkit().launch(options);
			break;

		default:
			throw new IllegalArgumentException("Unsupported browser: " + prop.getProperty("browser"));
		}
	}

	public static void readConfigPropertyFilePath() {
		try {
			prop = new Properties();
			String path = System.getProperty("user.dir") + File.separator + "src" + File.separator + "test"
					+ File.separator + "resources" + File.separator + "ConfigFiles" + File.separator
					+ "config.properties";
			FileReader file = new FileReader(path);
			prop.load(file);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
