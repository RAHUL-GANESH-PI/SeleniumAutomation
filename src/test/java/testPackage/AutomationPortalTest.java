package testPackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//import org.testng.annotations.Test;

import Utils.BaseTest;


public class AutomationPortalTest extends BaseTest{

	@org.testng.annotations.Test
	public void radioButtonTest() throws Exception {
		WebDriver driver = getWebDriver();
		goToWebsite(driver, "AutomationURL");
		driver.findElement(By.cssSelector("input[value='rao1']")).click();
	//	driver.findElement(By.cssSelector("input[value='radio1']")).click();
		//takeScreenshot(driver);
		driver.quit();
	}
	
}
