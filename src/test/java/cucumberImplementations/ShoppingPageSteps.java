package cucumberImplementations;

import static org.testng.Assert.assertEquals;

import java.util.ArrayList;

import org.openqa.selenium.WebDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.loginPage;
import pageObjects.shoppingPage;
import testPackage.BaseTest;

public class ShoppingPageSteps extends BaseTest {
	private WebDriver driver;
	private shoppingPage shoppingPage;
	private String purchaseItem;

	@Given("login to the shopping website")
	public void loginToShoppingWebsite() throws Exception {
		driver = getWebDriver();
		CucumberHooks.setDriver(driver);
		goToWebsite(driver, "Website");
		loginPage loginPage = new loginPage(driver);
		shoppingPage = loginPage.login(getUserName(), getPassword());
		loginPage.waitForTitle();
	}

	@Given("open the shopping website")
	public void openShoppingWebsite() throws Exception {
		driver = getWebDriver();
		CucumberHooks.setDriver(driver);
		goToWebsite(driver, "Website");
	}

	@When("open the cart")
	public void openCart() {
		shoppingPage.clickCartButton(driver);
	}

	@When("continue shopping")
	public void continueShopping() {
		shoppingPage.clickContinueShoppingBtn(driver);
	}

	@When("select the configured purchase item")
	public void selectConfiguredPurchaseItem() throws Exception {
		purchaseItem = getPurchaseItem();
		shoppingPage.selectingPurchaseItem(purchaseItem);
	}

	@When("select the purchase item from {string}")
	public void selectPurchaseItemFromExcel(String testcaseName) throws Exception {
		ArrayList<String> excelData = getExcelData(testcaseName);
		if (excelData.size() < 4) {
			throw new IllegalStateException("No purchase item data found for " + testcaseName);
		}
		purchaseItem = excelData.get(3);
		loginPage loginPage = new loginPage(driver);
		loginPage.login(excelData.get(1), excelData.get(2));
		loginPage.waitForTitle();
		shoppingPage = new shoppingPage(driver);
		shoppingPage.selectingPurchaseItem(purchaseItem);
	}

	@Then("the product details title should match the purchase item")
	public void configuredProductDetailsShouldMatch() throws Exception {
		assertEquals(
			shoppingPage.getProductDetailsTitle(getProductDetailURL()).toLowerCase(),
			purchaseItem.toLowerCase()
		);
	}

	@Then("the Excel purchase item details should match")
	public void excelProductDetailsShouldMatch() throws Exception {
		assertEquals(
			shoppingPage.getProductDetailsTitle(getProductDetailURL()).toLowerCase(),
			purchaseItem.toLowerCase()
		);
	}
}
