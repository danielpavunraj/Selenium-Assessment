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

public class tc3_validTruck extends Report{
	truckPage tp=new truckPage(hooks.driver);
	@When("enter valid payload {string} and enter valid total weight {string}")
	public void enter_valid_payload_and_enter_valid_total_weight(String payload, String weight) {
	    tp.enterPayload(payload);
	    tp.enterTotalweight(weight);
	}
	@Then("System navigate to next insurance data page in truck page")
	public void system_navigate_to_next_insurance_data_page_in_truck_page() throws IOException {
		logger=extent.startTest("Test case 3");

		//System.out.println(oldtitle+"\n"+newtitle);
	    boolean expResult=true,actResult=tc1_validAutomobile.oldtitle.equals(tc1_validAutomobile.newtitle)? false: true;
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
