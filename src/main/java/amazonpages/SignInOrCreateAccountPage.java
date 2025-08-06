package amazonpages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SignInOrCreateAccountPage extends CommonPage{

	public SignInOrCreateAccountPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	private By emailText= By.id("ap_email_login");
	private By continueButton= By.id("continue");
	
	public void enterEmail(String username) {
		
		driver.findElement(emailText).sendKeys(username);
		
	}
	
	public void clickContinue() {
		
		driver.findElement(continueButton).click();
	}
	
}
