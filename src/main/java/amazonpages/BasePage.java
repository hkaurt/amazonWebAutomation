package amazonpages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BasePage {
	WebDriver driver;

	private By pageHeading = By.xpath("//h1");

	public BasePage(WebDriver driver) {

		this.driver = driver;

	}

	public String getPageTitle() {

		return driver.getTitle();

	}

	public String getPageHeading() {

		return driver.findElement(pageHeading).getText();
	}
}
