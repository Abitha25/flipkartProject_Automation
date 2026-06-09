package pages;


import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import baseClass.library;
import resusableFunctions.seleniumReusable;
import utility.excelUtility;

public class searchPage extends library{
	
	seleniumReusable rf;
	public searchPage(WebDriver driver) {
		library.driver=driver;
		rf = new seleniumReusable(driver);
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//span[@role='button']")
	public WebElement logInClose;
	
	@FindBy(xpath="//form//*[@name='q']")
	public WebElement Searchtxt;
	
	@FindBy(xpath="//button[@type='submit']")
	WebElement searchbtn;
	
	@FindBy(xpath="//input[@placeholder='Search Brand']")
	WebElement filtersearchtxt;
	
	@FindBy(xpath="//*[text()='Samsung']")
	WebElement samsungChkbx;
	
	@FindBy(xpath="//*[@target='_blank']")
	List<WebElement> SearchResults;
	
	@FindBy(xpath="//select//option[@value='Min']")
	WebElement minPrice;
	
	@FindBy(xpath="//select//option[@value='Max']")
	WebElement maxPrice;

	@FindBy(xpath="//*[text()='Add to Compare']")
	List<WebElement> addToCompareChkbx;
	
	@FindBy(xpath="//span[contains(text(),'COMPARE')]")
	public WebElement compare;
	
	@FindBy(xpath="//*[@id='fk-compare-page']/div/div/div/div[1]/div[2]/div/div[1]")
	List<WebElement> compareresults;
	
	
	
	public void search(String text) {
		
		rf.enterValue(Searchtxt, text);
		
	}
	public void clickSearch() {
		Searchtxt.sendKeys(Keys.ENTER);
			
	}
	public void filterbyBrand(String brandName) {
		rf.enterValue(filtersearchtxt, brandName);
		samsungChkbx.click();
		
		
	}
	public void printSearchResult() {
	
		List<WebElement> freshResults = driver.findElements(By.xpath("//*[@target='_blank']"));
		rf.multipleGetText(freshResults);
		
	}
	
	public void pricefilter(String lowvalue, String highvalue) {
		Select lowPrice = new Select(minPrice);
		lowPrice.selectByValue(lowvalue);
		
		Select highPrice = new Select(minPrice);
		highPrice.selectByValue(highvalue);
		
	}
	public void addToCompare(int n) {
		int i=0;
		for (WebElement element:addToCompareChkbx) {
			if(i<n) {
				element.click();
				i++;
				
			}
			else break;
		}
		
	}
	public void printCompareresults() {
		rf.multipleGetText(compareresults);
		
	}
	@FindBy(xpath="//img[@title='Flipkart']")
	WebElement home;
	public void searchWithExcel() throws IOException, InterruptedException {
		excelUtility excel = new excelUtility();
		// Dynamically read all values from Testdata sheet, first column (index 0)
		String[] values = excel.getColumnValues("Testdata", 0);
		int rownum=values.length;
		int i=1;
		for (String text : values) {
			if (text == null || text.trim().isEmpty()) {
				continue;
			}
			
			rf.enterValue(Searchtxt, text);
			Searchtxt.sendKeys(Keys.ENTER); 
			
			while(i<=rownum) {
				
				if (home.isDisplayed()) {
					excel.writeValuestoExistingExcel("Testdata", i, 1, "passed");
				} else {
					excel.writeValuestoExistingExcel("Testdata", i, 1, "Failed");
				}
				i++;
				
				
			}
			rf.navigateBack();
		}
	}


	
	
	
}
