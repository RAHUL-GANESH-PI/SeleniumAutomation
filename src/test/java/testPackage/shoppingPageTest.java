package testPackage;

import static org.testng.Assert.assertEquals;

import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import pageObjects.loginPage;
import pageObjects.shoppingPage;

public class shoppingPageTest extends BaseTest {

	ChromeOptions options = new ChromeOptions();

	@Test
	public void goCartAndBackVerification() throws IOException {
		WebDriver driver = getWebDriver();
		goToWebsite(driver, "Website");
		loginPage loginPage = new loginPage(driver);
		shoppingPage shoppingPage = loginPage.login(getUserName(), getPassword());
		shoppingPage.clickCartButton(driver);
		shoppingPage.clickContinueShoppingBtn(driver);
		assertEquals(driver.getTitle(), "Let's Shop");
		driver.quit();
	}

	@Test
	public void addToCartUsingGlobalDataPropFile() throws IOException {
		WebDriver driver = getWebDriver();
		goToWebsite(driver, "Website");
		loginPage loginPage = new loginPage(driver);
		shoppingPage shoppingPage = loginPage.login(getUserName(), getPassword());
		List<WebElement> cartItems = shoppingPage.getAllShoppingListItems(driver);
		shoppingPage.selectingPurchaseItem(getPurchaseItem());
		assertEquals(shoppingPage.getProductDetailsTitle(getProductDetailURL()).toLowerCase(),
				getPurchaseItem().toLowerCase());
		driver.quit();
	}
	
	@Test
	public void addToCartUsingExcelData() throws IOException {
		WebDriver driver = getWebDriver();
		goToWebsite(driver, "Website");
		loginPage loginPage = new loginPage(driver);
		ArrayList<String> xlData = getExcelData("Testcase2");
		shoppingPage shoppingPage = loginPage.login(xlData.get(1), xlData.get(2));
		List<WebElement> cartItems = shoppingPage.getAllShoppingListItems(driver);
		shoppingPage.selectingPurchaseItem(xlData.get(3));
		assertEquals(shoppingPage.getProductDetailsTitle(getProductDetailURL()).toLowerCase(),
				getPurchaseItem().toLowerCase());
		driver.quit();
	}

}
