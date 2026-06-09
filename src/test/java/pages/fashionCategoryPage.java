package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baseClass.library;
import resusableFunctions.seleniumReusable;

public class fashionCategoryPage extends library {

	seleniumReusable rf;

	public fashionCategoryPage(WebDriver driver) {
		library.driver = driver;
		rf = new seleniumReusable(driver);
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//span[text()='Baby & Kids']")
	WebElement KidsCategory;

	@FindBy(xpath = "//a[@title='Dresses & Skirts']")
	WebElement Dresses;

	@FindBy(xpath = "//div[text()='Price -- Low to High']")
	public WebElement PriceLowtoHigh;

	public void moveKidsCategory() {
		rf.mouseHover(KidsCategory);
	}

	public void movetoDresses() throws InterruptedException {
		if (!Dresses.isDisplayed()) {
			Thread.sleep(2000);
			rf.scrolldown(Dresses);
			rf.moveElement(Dresses);

		}
	}

}
