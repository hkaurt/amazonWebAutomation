package amazonpages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ContinueShoppingPage extends BasePage {

	public ContinueShoppingPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	private By continueShoppingButton = By.xpath("//button[text()='Continue shopping']");

	public void clickContinueShoppingBtn() {

		driver.findElement(continueShoppingButton).click();

	}
}
