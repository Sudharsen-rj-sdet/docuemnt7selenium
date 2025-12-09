package stepdefinition;

import static org.testng.Assert.assertTrue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import pageObject.Baseclass;
import pageObject.register;

public class tc1_register {

    register reg;
    String beforeUrl;
    String afterUrl;
    
    @Given("the user in register page")
    public void the_user_in_register_page() {
        Baseclass.launchBrowser();  
        beforeUrl = Baseclass.driver.getCurrentUrl();  
    }


    @When("the user enters valid registration details")
    public void the_user_enters_valid_registration_details() {
        reg = new register(Baseclass.driver);  
        reg.enterMail("testuser@example.com");
        reg.enterPass("password123");
        reg.clickButton();  
    }


    @Then("he reaches the new account page")
    public void he_reaches_the_new_account_page() {
        afterUrl = Baseclass.driver.getCurrentUrl();  
        assertTrue(!beforeUrl.equals(afterUrl), "URL did not change after registration!");

        Baseclass.closeBrowser();  
    }
}
