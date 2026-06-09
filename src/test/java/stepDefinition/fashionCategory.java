package stepDefinition;

import baseClass.library;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.fashionCategoryPage;

import resusableFunctions.seleniumReusable;

public class fashionCategory  extends library{
	fashionCategoryPage fcp;
	
	seleniumReusable rf = new seleniumReusable(driver);
@Given("move to kids category")
public void move_to_kids_category() {
	if(fcp == null) {
		fcp = new fashionCategoryPage(driver);
	}
	fcp.moveKidsCategory();
}

@When("move to Girls Dresses and sort by price")
public void move_to_Girls_Dresses_and_sort_by_price() throws InterruptedException {
	fcp.movetoDresses();
	fcp.PriceLowtoHigh.click();
}


@When("select dress and click")
public void select_dress_and_click() {
   
}

@Then("it displays relevant detail and assert title")
public void it_displays_relevant_detail_and_assert_title() {
	rf.screenshot("/flipkartProject/src/test/resources/Screenshots/image.png");
	logger.info("Title:"+driver.getTitle());
	
}



}
