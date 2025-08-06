package amazonpages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckOutPage extends BasePage {

	public CheckOutPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	private By paymentMethod = By.xpath("//div[@id='checkout-paymentOptionPanel']/h2");

	public String getPaymentMethodText() {

		return driver.findElement(paymentMethod).getText();

	}
	
}
