package cucumberImplementations;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.WebDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.loginPage;
import pageObjects.shoppingPage;
import testPackage.BaseTest;

public class loginTestCucumber extends BaseTest {
	WebDriver driver;
	loginPage loginPage;
	
	@Given("launch browser")
	public void launch_Browser() throws Exception {
		this.driver = getWebDriver();
		CucumberHooks.setDriver(this.driver);
		this.loginPage = new loginPage(driver);
		goToWebsite(driver, "Website");
	}
	
	@When("Give {string} and {string} and login")
	public void Give_userName_And_Password_And_Login(String userName,String password) throws Exception {
		loginPage.login(userName, password);
		loginPage.waitForTitle();
	}

	@When("reset password for {string} to {string}")
	public void reset_password(String email, String password) throws Exception {
		loginPage.forgotpwrd(email, password, password);
		loginPage.waitforElements();
	}

	@When("login with the configured credentials")
	public void login_with_configured_credentials() throws Exception {
		loginPage.login(getUserName(), getPassword());
		loginPage.waitForTitle();
	}
	
	@Then("Check the title of the page is {string}")
	public void check_The_Title_Of_The_Page(String title) {
		assertEquals(CucumberHooks.getDriver().getTitle(), title);
	}
}
