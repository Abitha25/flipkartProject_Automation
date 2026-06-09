package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baseClass.library;
import resusableFunctions.seleniumReusable;

public class addToCartPages extends library{
	
	seleniumReusable rf;
	public addToCartPages(WebDriver driver) {
		library.driver=driver;
		rf = new seleniumReusable(driver);
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath="//img[@title='Flipkart']")
	public WebElement homepage;
	@FindBy(xpath="//div[contains(text(),'Home')]")
	public WebElement HomeCategory;
	
	@FindBy(xpath="//div[contains(text(),'Decor')]")
	public
	WebElement Decor;
	
	
	@FindBy(xpath="//div[contains(text(),'Newest First')]")
	public
	WebElement filterNew;
	
	@FindBy(xpath="//a[@target='_blank']")
	public
	WebElement firstProduct;
	
	
	@FindBy(xpath="//div[text()='Select delivery location']")
	WebElement location;
	@FindBy(xpath="//div[contains(text(),'Use my current location')]")
	WebElement currentlocation;
	
	@FindBy(xpath="//div[text()='Add to cart']")
	public
	WebElement addtocart;
	
	@FindBy(xpath="//div[text()='Go to cart']")
	public
	WebElement cart;
	
	@FindBy(xpath="//div[text()='Total Amount ']/parent::div")
	public WebElement TotalCartAmt;
	
	public void selectDeliveryLocation() {
		location.click();
		currentlocation.click();
		System.out.println("Location Selected");		
	}
	public void addcart() {
		addtocart.click();
	}
	

}
