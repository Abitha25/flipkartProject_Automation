package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baseClass.library;
import resusableFunctions.seleniumReusable;


public class filters extends library{
	
	seleniumReusable rf;
	public filters(WebDriver driver) {
		library.driver=driver;
		rf = new seleniumReusable(driver);
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//option[@value='Min']/parent::select")
	WebElement minprice;
	
	@FindBy(xpath="//option[@value='Max']/parent::select")
	WebElement maxprice;
	
	@FindBy(xpath="//label//div[text()='2 GB']")
	WebElement ram;
	
	
	public void minPrice(String min) {
		rf.scrolldown(minprice);
		rf.dropdown_value(minprice, min);
		
	}
	public void maxPrice(String min) {
		rf.scrolldown(maxprice);
		rf.dropdown_value(maxprice, min);
		
	}
	public void ram(String ramvalue) {
		rf.scrolldown(ram);
		rf.click(ram);
	}
	

}
