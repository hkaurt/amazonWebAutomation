package amazonpages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SignInPage extends CommonPage {

	public SignInPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	private By passwordText= By.id("ap_password");
	
	private By signInButton= By.id("signInSubmit");
	
	public void enterPassword(String password) {
		
		driver.findElement(passwordText).sendKeys(password);
		
	}
	
	public void clickSignIn() {
		
		driver.findElement(signInButton).click();
		
	}
	
}
