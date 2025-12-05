package stepdefinition;

import static org.testng.Assert.assertEquals;

import java.io.IOException;

import com.relevantcodes.extentreports.LogStatus;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.Allure;
import pageObject.truckPage;
import utility.Report;
import utility.Screenshot;

public class tc4_invalidTruck extends Report{
	truckPage tp=new truckPage(hooks.driver);
	@When("enter invalid payload {string} and enter invalid total weight {string}")
	public void enter_invalid_payload_and_enter_invalid_total_weight(String string, String string2) {
	    
	}
	@Then("System display error message in truck page")
	public void system_display_error_message_in_truck_page() throws IOException {
		logger=extent.startTest("Test case 4");
	    boolean expResult=false,actResult=tc1_validAutomobile.oldtitle.equals(tc1_validAutomobile.newtitle)? false: true;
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
