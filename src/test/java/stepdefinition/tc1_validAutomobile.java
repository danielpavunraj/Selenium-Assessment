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

public class tc1_validAutomobile extends Report{
	automobilePage ap=new automobilePage(hooks.driver);
	static String oldtitle;
	static String newtitle;
	@When("user select valid make \"{int}\"and enter valid engineperformance \"{int}\"")
	public void user_select_valid_make_and_enter_valid_engineperformance(Integer make, Integer engine) {
	    ap.selectMake(make);
	    ap.enterEngineperformance(engine);
	}
	@When("enter valid Date of manufactor {string} and select valid no of seat {string}")
	public void enter_valid_date_of_manufactor_and_select_valid_no_of_seat(String date, String seat) {
	    ap.enterManufactordate(date);
	    ap.selectNoofseat(seat);
	}
	@When("select valid fuel type {string} and enter valid list price {string}")
	public void select_valid_fuel_type_and_enter_valid_list_price(String fuel, String price) {
	    ap.selectFuel(fuel);
	    ap.enterListprice(price);
	}
	@When("enter valid licence plate number {string} and enter valid annual mileage {string}")
	public void enter_valid_licence_plate_number_and_enter_valid_annual_mileage(String licence, String mileage) {
	    ap.enterLicenceplate(licence);
	    ap.enterAnnualmileage(mileage);
	}
	@When("click valid data click next button")
	public void click_valid_data_click_next_button() {
		oldtitle=hooks.driver.getTitle();
	    ap.clickENext();
	    newtitle=hooks.driver.getTitle();
	}
	@Then("System navigate to next insurance data page")
	public void system_navigate_to_next_insurance_data_page() throws IOException {
	    logger=extent.startTest("Test case 1");

		System.out.println(oldtitle+"\n"+newtitle);
	    boolean expResult=true,actResult=oldtitle.equals(newtitle)? false: true;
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
