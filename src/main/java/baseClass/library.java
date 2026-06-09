package baseClass;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class library {

	public static WebDriver driver;
	protected static Logger logger = null;
	public static WebDriver WebDriverManager() throws IOException {
		FileInputStream fis = new FileInputStream(
				System.getProperty("user.dir") + "//src//test//resources//global.properties");
		Properties prop = new Properties();
		prop.load(fis);
		String url = prop.getProperty("url");
		String browser_properties = prop.getProperty("browser");
		String browser_maven = System.getProperty("browser");
		// result = testCondition ? value1 : value2

		String browser = browser_maven != null ? browser_maven : browser_properties;

		logger = Logger.getLogger(library.class);
		PropertyConfigurator.configure("src/test/resources/Properties/log4j.properties");
		if (driver == null) {
			if (browser.equalsIgnoreCase("chrome")) {
				System.setProperty("webdriver.chrome.driver", "C:\\Windows\\webdriver\\chromedriver.exe");
				driver = new ChromeDriver();// driver gets the life
				logger.info("**********chrome browserLaunched***********");
			}
			if (browser.equalsIgnoreCase("edge")) {
				System.setProperty("webdriver.edge.driver", "C:\\Windows\\webdriver\\edgedriver");
				driver = new EdgeDriver();
				logger.info("**********edge browserLaunched***********");
			}
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
			driver.get(url);
			logger.info("**********Applicatio Launched***********");
			driver.manage().window().maximize();
		}

		return driver;

	}

}
