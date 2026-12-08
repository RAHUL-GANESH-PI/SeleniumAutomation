package cucumberImplementations;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.WebDriver;

import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.loginPage;
import testPackage.BaseTest;

public class loginTestCucumber extends BaseTest {
	WebDriver driver;
	loginPage loginPage;
	
	@Given("launch browser")
	public void launch_Browser() throws Exception {
		this.driver = getWebDriver();
		this.loginPage = new loginPage(driver);
		goToWebsite(driver, "Website");
	}
	
	@When("Give {string} and {string} and login")
	public void Give_userName_And_Password_And_Login(String userName,String password) throws Exception {
		loginPage.login(userName, password);
		loginPage.waitForTitle();
	}
	
	@Then("Check the title of the page is {string}")
	public void check_The_Title_Of_The_Page(String title) {
		assertEquals(driver.getTitle(), title);
	}

	@After
	public void quitBrowser() {
		if (driver != null) {
			driver.quit();
		}
	}
}
