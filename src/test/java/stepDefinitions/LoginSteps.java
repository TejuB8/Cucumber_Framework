package stepDefinitions;

import java.util.List;
import java.util.Map;

import org.testng.Assert;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;

public class LoginSteps {
	
	LoginPage loginPage;
	
	
	@Given("User is on the login page")
	public void user_is_on_loginpage() {
		loginPage=new LoginPage();
		loginPage.openLoginPage();
	}
	
	@When("User enters username {string} and password {string}")
	 public void user_enters_username_and_password(String username, String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();
    }
	
	@Then("User should see the dashboard")
	public void user_should_see_the_dashboard() {
		Assert.assertTrue(loginPage.isDashboardDisplayed());
	}
	
	@When("User enters following credentials")
	public void user_enters_following_credentials(DataTable dataTable) {
	    List<Map<String, String>> data = dataTable.asMaps(String.class, String.class);

	    for (Map<String, String> row : data) {
	        String username = row.get("username");
	        String password = row.get("password");
	        
	        loginPage.enterUsername(username);
	        loginPage.enterPassword(password);
	        loginPage.clickLogin();

	    }

}
	
	@Then("User should see error message")
	public void user_should_see_error_message() {
		Assert.assertTrue(loginPage.isErrorDisplayed());
	}
}
