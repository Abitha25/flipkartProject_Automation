package stepDefinition;



import baseClass.library;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.searchPage;
import resusableFunctions.seleniumReusable;

public class multipleProductSearch extends library{
	
	searchPage sp;
	seleniumReusable rf;
@Given("Enter {string} in search field")
public void enter_in_search_field(String text) {
	if(sp == null) {
		sp = new searchPage(driver);
	}
	rf = new seleniumReusable(driver);
	rf.selectAllaction(sp.Searchtxt);
	sp.search(text);
    
}

@When("click Search Button")
public void click_search_button() {
	sp.clickSearch();
   
}

@Then("It navigate to next page nad display the corresponding page")
public void it_navigate_to_next_page_nad_display_the_corresponding_page() throws InterruptedException {
	
	logger.info("Title:" +driver.getTitle());
	Thread.sleep(2000);
   rf.screenshot("src/test/resources/Screenshots/searchProduct.png");
   
}


}
