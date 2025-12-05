package stepdefinition;

import static org.testng.Assert.assertEquals;

import java.io.IOException;

import com.relevantcodes.extentreports.LogStatus;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Allure;
import pageObject.automobilePage;
import utility.Report;
import utility.Screenshot;

public class tc2_invalidAutomobile extends Report{
	automobilePage ap=new automobilePage(hooks.driver);
	String oldtitle,newtitle;
	
	@When("user select invalid make \"{int}\"and enter invalid engineperformance \"{int}\"")
	public void user_select_invalid_make_and_enter_invalid_engineperformance(Integer make, Integer engine) {
		ap.selectMake(make);
	    ap.enterEngineperformance(engine);
	}
	@When("enter invalid Date of manufactor {string} and select invalid no of seat {string}")
	public void enter_invalid_date_of_manufactor_and_select_invalid_no_of_seat(String date, String seat) {
		ap.enterManufactordate(date);
	    ap.selectNoofseat(seat);
	}
	@When("select invalid fuel type {string} and enter invalid list price {string}")
	public void select_invalid_fuel_type_and_enter_invalid_list_price(String fuel, String price) {
		 ap.selectFuel(fuel);
		 ap.enterListprice(price);
	}
	@When("enter invalid licence plate number {string} and enter invalid annual mileage {string}")
	public void enter_invalid_licence_plate_number_and_enter_invalid_annual_mileage(String licence, String mileage) {
		ap.enterLicenceplate(licence);
	    ap.enterAnnualmileage(mileage);
	}
	@When("click invalid data click next button")
	public void click_invalid_data_click_next_button() {
		oldtitle=hooks.driver.getTitle();
	    ap.clickENext();
	    newtitle=hooks.driver.getTitle();
	}
	@Then("System display error message")
	public void system_display_error_message() throws IOException {
		logger=extent.startTest("Test case 2");
		System.out.println(oldtitle+"\n"+newtitle);
	    boolean expResult=false,actResult=oldtitle.equals(newtitle)? false: true;
	    try {
	    	assertEquals(actResult, expResult);
	    	logger.log(LogStatus.PASS, "Test is passed");
	    	Allure.step("Successfull");
	    }
	    catch (AssertionError e) {
	    	logger.log(LogStatus.FAIL, "Test is Failed");
	    	Screenshot.takeScreenshot(hooks.driver);
	    	Allure.addAttachment("Failed", e.getMessage());
	    }
	    finally {
	    	extent.endTest(logger);
	    }
	}

}
