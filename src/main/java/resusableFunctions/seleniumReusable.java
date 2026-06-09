package resusableFunctions;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import baseClass.library;
import io.cucumber.java.Scenario;

public class seleniumReusable extends library {
	// This class will have common methods like sendkeys, click, screenshots, upload/ download file, drag and drop 
	Actions action;
	public seleniumReusable(WebDriver driver) {
		library.driver=driver;
		
		
	}
	public void enterValue(WebElement element, String text) {
		try {
			element.sendKeys(text);
		}
		catch(Exception e) {
			logger.info("unable to enter teest in search field");
		}
	}
	public void click(WebElement element) {
		try {
			element.click();
		}
		catch(Exception e) {
			logger.info("**************************Element not clickable");

		}
	}

	public void screenshot(String path) {
		TakesScreenshot screenshot = (TakesScreenshot)driver;
		File sourceFile=screenshot.getScreenshotAs(OutputType.FILE);
		try {
			FileUtils.copyFile(sourceFile, new File(path));
		} catch (IOException e) {
			logger.info("unable to take screenshot");
		
		}
	}
	
	
	
	public void multipleGetText(List<WebElement> element) {
		try {
			List<WebElement> text=element;
			logger.info("Total elements found: " + text.size());
			
			for(WebElement textcount:text) {
				try {
					String totalList = textcount.getText();
					if(totalList != null && !totalList.isEmpty()) {
						logger.info(totalList);
					}
				} catch(StaleElementReferenceException e) {
					logger.info("Element became stale, skipping: " + e.getMessage());
				}
			}
		} catch(Exception e) {
			logger.info("Error getting text from elements: " + e.getMessage());
		}
		
	}
	
	public void GetValue(WebElement element)
	{
		String text=element.getText();
	    logger.info("text get from element"+text);
	}
	public void dropdown_value(WebElement dpelement,String value) {
		Select dp = new Select(dpelement);
		dp.selectByValue(value);
	}
	public void dropdown_visibleText(WebElement dpelement,String value) {
		Select dp = new Select(dpelement);
		dp.selectByVisibleText(value);
	}
	
	public void scrolldown(WebElement element) {
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].click()", element);
	}
	
	public void mouseHover(WebElement element) {
		action= new Actions(driver);
		action.moveToElement(element).build().perform();
		
	}
	public void moveElement(WebElement element) {
		action= new Actions(driver);
		action.moveToElement(element).click().build().perform();
		
	}
	
	public void selectAllaction(WebElement searchtxt) {
		Actions act=new Actions(driver);
		act.moveToElement(searchtxt).click();
		act.keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).perform();

		
	}
	
	public void switchchildWindow() {
		Set<String> windowIDs= driver.getWindowHandles();
		List<String> windowList= new ArrayList<String>(windowIDs);
		//String parentWindow= windowList.get(0);
		
		String childWindow= windowList.get(1);
		logger.info(childWindow);
		logger.info("switching to child window");
		driver.switchTo().window(childWindow);
		logger.info("switched to child window");
	}
	
	public void navigateBack() {
		driver.navigate().back();
	}
	
	public void attachScreenshot(Scenario CucumberScenario) {
		final byte[] screenshot=((TakesScreenshot)driver).getScreenshotAs(OutputType.BYTES);
		CucumberScenario.attach(screenshot, "image/png", "FlipkartAutomation");
	}

}
