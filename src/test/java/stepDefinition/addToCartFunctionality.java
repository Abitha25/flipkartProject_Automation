package stepDefinition;

import baseClass.library;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.addToCartPages;
import resusableFunctions.seleniumReusable;

public class addToCartFunctionality extends library{
	addToCartPages cp;
	seleniumReusable rf= new seleniumReusable(driver);
@Given("move to home page")
public void move_to_home_page() {
	
	if(cp == null) {
		cp = new addToCartPages(driver);
	}
	
	if(cp.HomeCategory.isDisplayed()) {
		System.out.println(" home category is displayed");
		
	}
	
	else {
		System.out.println("move to home page");
		cp.homepage.click();
	}
		
}



@When("move to Home category")
public void move_to_home_category() {
	cp.HomeCategory.click();
	
    
}

@When("move to Decor")
public void move_to_decor() throws InterruptedException {
	logger.info("select Decor sub category");
	if(cp.Decor.isDisplayed()) {
		rf.moveElement(cp.Decor);
		logger.info("selected Decor sub category");
	}
	else {
	Thread.sleep(2000);
	rf.scrolldown(cp.Decor);
	logger.info("waiting for Decor sub category");
	rf.moveElement(cp.Decor);
	}
}

@When("Select product and select delivery location")
public void select_product_and_select_delivery_location() throws InterruptedException {
	Thread.sleep(2000);
	rf.moveElement(cp.filterNew);
	Thread.sleep(2000);
	logger.info("filtered to newest");
	//rf.scrolldown(cp.firstProduct);
	rf.moveElement(cp.firstProduct);
	logger.info("opened first product");
	rf.switchchildWindow();
	cp.selectDeliveryLocation();	
	
  
}

@When("click on Add to cart")
public void click_on_add_to_cart() {
	cp.addtocart.click();
}

@Then("open cart and verify the total amount")
public void open_cart_and_verify_the_total_amount() {
	cp.cart.click();
	String TotalCartAmount=cp.TotalCartAmt.getText();
	logger.info(TotalCartAmount);
   
}




}
