package cucumberImplementations;

import org.openqa.selenium.WebDriver;

import io.cucumber.java.After;

public class CucumberHooks {
	private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

	public static void setDriver(WebDriver webDriver) {
		driver.set(webDriver);
	}

	public static WebDriver getDriver() {
		return driver.get();
	}

	@After
	public void quitBrowser() {
		WebDriver webDriver = driver.get();
		if (webDriver != null) {
			webDriver.quit();
		}
		driver.remove();
	}
}
