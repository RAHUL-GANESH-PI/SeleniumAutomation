package testPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import Utils.BaseTest;
import listeners.Retry;

public class AutomationPortalTest extends BaseTest {

	@Test(retryAnalyzer=Retry.class)
	public void radioButtonTest() throws Exception {
		WebDriver driver = getWebDriver();
		goToWebsite(driver, "AutomationURL");
		//driver.findElement(By.cssSelector("input[value='rao1']")).click();
		driver.findElement(By.cssSelector("input[value='radio1']")).click();
		driver.quit();
	}

}
