package hooks;

import java.io.IOException;

import baseClass.library;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.Scenario;
import resusableFunctions.seleniumReusable;
import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;

public class hooks extends library{
	
	private static boolean appLaunched = false;
	public static Scenario scenario;
	seleniumReusable rf ;
	@BeforeAll
	public static void beforeScenario() throws IOException {
		if (!appLaunched) {
			WebDriverManager();
			appLaunched = true;
			logger.info("Browser launched once for this feature");
		} else {
			logger.info("**********Browser already running**************");
		}
	}
	@Before
	public void test(Scenario CucumberScenario) throws IOException {
		scenario=CucumberScenario;
		WebDriverManager();
	}
	
	@After
	public void cleanup(Scenario scenario) {
		rf = new seleniumReusable(driver);
		rf.attachScreenshot(scenario);
		
	}
	
	/*
	 * @AfterAll public static void tearDown() { if (driver != null) {
	 * driver.quit(); }
	 * logger.info("***************Browser closed******************"); }
	 */


	
	// Call this method to reset for next test run
	public static void resetAppLaunched() {
		appLaunched = false;
	}
}
