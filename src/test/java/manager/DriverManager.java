package manager;

import org.openqa.selenium.WebDriver;

public class DriverManager {

	private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

	// if dont want to create object of class, make its constructor private
	private DriverManager() {

	}

	public static void setDriver(WebDriver driverInstance) {
		driver.set(driverInstance);
	}

	public static WebDriver getDriver() {
		return driver.get();
	}

	public static void quitDriver() {
		if (getDriver() != null) {
			getDriver().quit();
			driver.remove();
		}
	}
}
