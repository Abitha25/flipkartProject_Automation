package stepDefinition;

import baseClass.library;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.filters;
import pages.searchPage;


public class filterProduct extends library{
	
	filters fp;
	searchPage sp;

@When("select specific brand {string}")
public void select_specific_brand(String brandName) {
	if(sp == null) {
		sp = new searchPage(driver);
	}
	sp.filterbyBrand(brandName);
   
}



@Then("select min Price {string}")
public void select_min_price(String minPriceValue) {
	fp = new filters(driver);
	fp.minPrice(minPriceValue);
}

@Then("select max Price {string}")
public void select_max_price(String maxPriceValue) {
    fp.maxPrice(maxPriceValue);
}

@Then("Select Ram {string}")
public void select_ram(String ramtype) {
	fp.ram(ramtype);
    
}




}
