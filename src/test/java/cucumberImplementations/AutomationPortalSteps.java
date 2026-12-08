package cucumberImplementations;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import testPackage.BaseTest;

public class AutomationPortalSteps extends BaseTest {
	private WebDriver driver;
	private WebElement radioButton;

	@Given("open the Automation Practice portal")
	public void openAutomationPortal() throws Exception {
		driver = getWebDriver();
		CucumberHooks.setDriver(driver);
		goToWebsite(driver, "AutomationURL");
	}

	@When("select the radio button")
	public void selectRadioButton() {
		radioButton = driver.findElement(By.cssSelector("input[value='radio1']"));
		radioButton.click();
	}

	@Then("the radio button should be selected")
	public void radioButtonShouldBeSelected() {
		assertTrue(radioButton.isSelected());
	}
}
