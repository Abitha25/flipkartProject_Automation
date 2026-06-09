package stepDefinition;

import java.io.IOException;


import org.testng.Assert;

import baseClass.library;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.searchPage;
import resusableFunctions.seleniumReusable;

public class searchProduct extends library {
	searchPage sp;
	seleniumReusable rf;

@Given("Launch Filpkart Application")
public void launch_filpkart_application() throws IOException {
	WebDriverManager();
	
	
   
}

@When("close the login popup window")
public void close_the_login_popup_window() {
	sp = new searchPage(driver);
	try{
		if(sp.logInClose.isDisplayed())
			sp.logInClose.click();
	   logger.info("closed login window");
	}
	catch(Exception e) {
		logger.info("element not visible");
	}

    
}

@Then("It should navigate to Home page")
public void it_should_navigate_to_home_page() {
	String Title = driver.getTitle();
	logger.info(Title);
  
}



@Given("Enter product name in search field")
public void enter_product_name_in_search_field() {
	if(sp == null) {
		sp = new searchPage(driver);
	}
	sp.search("Mobiles");
    
}

@When("Clicking on Search button")
public void clicking_on_search_button() {
	sp.clickSearch();
    
}

@Then("Navigate to search result and display list of products")
public void navigate_to_search_result_and_display_list_of_products() {
	String Title = driver.getTitle();
    Assert.assertTrue(Title.contains("Mobiles"));
   logger.info("Search completed successfully");
    
}


@Then("extract the search result and print")
public void extract_the_search_result_and_print() {
	
	sp.printSearchResult();
	logger.info("***************Printed the search results********************");
	
}




}
