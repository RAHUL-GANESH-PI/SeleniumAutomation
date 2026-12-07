package testPackage;

import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import listeners.Retry;

public class AutomationPortalTest extends BaseTest {

//	@Test(retryAnalyzer=Retry.class)
//	public void radioButtonTest() throws Exception {
//		WebDriver driver = getWebDriver();
//		goToWebsite(driver, "AutomationURL");
//		//driver.findElement(By.cssSelector("input[value='rao1']")).click();
//		driver.findElement(By.cssSelector("input[value='radio1']")).click();
//		driver.quit();
//	}
	
	@Test
	public void excelData() throws Exception {
		ArrayList<String> list = getExcelData("Password");
		list.stream().forEach(n -> System.out.println(n));
	}

}
