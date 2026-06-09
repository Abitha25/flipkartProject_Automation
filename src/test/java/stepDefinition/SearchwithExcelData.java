package stepDefinition;

import java.io.IOException;

import baseClass.library;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

import pages.searchPage;
import resusableFunctions.seleniumReusable;

public class SearchwithExcelData extends library{
	searchPage sp;
	seleniumReusable rf;
@Given("Enter saerch text in search field")
public void enter_saerch_text_in_search_field() throws IOException, InterruptedException {
      if(sp == null) {
		sp = new searchPage(driver);
	}
   
  sp.searchWithExcel();
}

@When("click search icon")
public void click_search_icon() {
	// Ensure page object is initialized
	if (sp == null) {
		sp = new searchPage(driver);
	}
	// Actually trigger the search (ENTER submits from search box)
	sp.clickSearch();
}



}
