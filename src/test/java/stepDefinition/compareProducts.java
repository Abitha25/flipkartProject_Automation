
package stepDefinition;


import baseClass.library;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.searchPage;
import resusableFunctions.seleniumReusable;

public class compareProducts extends library {

	searchPage sp;
	seleniumReusable rf;

	@Given("Select products to compare {int}")
	public void select_products_to_compare_(Integer no) {
		if (sp == null) {
			sp = new searchPage(driver);
		}
		sp.addToCompare(no);

	}

	@When("click on compare")
	public void click_on_compare() {
		sp.compare.click();

	}

	@Then("extract the compare result and print")
	public void extract_the_compare_result_and_print() {
		if (rf == null) {
			rf = new seleniumReusable(driver);
		}
		rf.screenshot("src/test/resources/Screenshots/compareProduct.png");

	}
}
