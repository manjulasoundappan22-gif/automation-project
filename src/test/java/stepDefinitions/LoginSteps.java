package stepDefinitions;


import org.junit.Assert;

import hooks.Hooks;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;



public class LoginSteps {
	LoginPage loginPage;
	@Given("user is on login page")
	public void user_is_on_login_page() {
	    Hooks.driver.get("https://the-internet.herokuapp.com/login");
	    loginPage = new LoginPage(Hooks.driver);  
	}
	@When("user enters {string} and {string}")
	public void user_enters_credentials(String username, String password) {

	    System.out.println("Username: " + username);
	    System.out.println("Password: " + password);

	    loginPage.enterUsername(username);
	    loginPage.enterPassword(password);
	    loginPage.clickLogin();
	}
	
	@Then("user should validate {string}")
	public void user_should_validate(String result) {

	    String msg = loginPage.getMessage();
	    System.out.println("Message: " + msg);

	    if(result.equalsIgnoreCase("success")) {
	        Assert.assertTrue(msg.contains("You logged into a secure area!"));
	    } else {
	        Assert.assertTrue(msg.contains("Your username is invalid!"));
	    }
	}
}
	

