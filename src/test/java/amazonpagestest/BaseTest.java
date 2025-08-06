package amazonpagestest;

import java.io.IOException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import manager.DriverManager;

public class BaseTest {

	WebDriver driver;

	@BeforeMethod
	@Parameters("browser")
	protected void launchSite(String browser) throws IOException {

		//String browser = BaseUtils.getConfigValue("browser");

		switch (browser.toLowerCase()) {

		case "chrome":
			DriverManager.setDriver(new ChromeDriver());
			break;

		case "firefox":
			DriverManager.setDriver(new FirefoxDriver());
			break;
		
		case "edge":
			DriverManager.setDriver(new EdgeDriver());

			break;
		case "safari":
			DriverManager.setDriver(new SafariDriver());

			break;
		default:
			System.out.println("Invalid Driver");
			break;

		}

		DriverManager.getDriver().manage().window().maximize();

	}

	@AfterMethod
	protected void end() throws IOException {

		//driver.quit();
		DriverManager.quitDriver();
		
	}

}
