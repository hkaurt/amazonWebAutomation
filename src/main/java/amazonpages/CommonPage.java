package amazonpages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class CommonPage extends BasePage {

	public CommonPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	private By navAmazonLogo = By.id("nav-logo");
	private By navSearchTextBar = By.id("twotabsearchtextbox");
	private By navSearchButton = By.id("nav-search-submit-button");
	private By navAccountsListsLink = By.id("nav-link-accountList");
	private By hamburgerMenu = By.id("nav-hamburger-menu");
	private By signoutLink = By.xpath("//a[@id='nav-item-signout']/span");
	private By signInLink = By.xpath("//div[@id='nav-flyout-ya-signin']//span");
	
	Actions action= new Actions(driver);

	public void hoverToAccountsLists() {
		
	WebElement accountsListsEle=driver.findElement(navAccountsListsLink);
	action.moveToElement(accountsListsEle).perform();
		
	}

	public void clickToGoSignInPage() {
		hoverToAccountsLists();
		action.moveToElement(driver.findElement(signInLink)).click().perform();
	}

	public void signOut() {
	   hoverToAccountsLists();
	   driver.findElement(signoutLink).click();
		
	}

	public void searchforProduct(String searchTerm) {

		driver.findElement(navSearchTextBar).sendKeys(searchTerm);

		driver.findElement(navSearchButton).click();

	}

	public void clickAmazonLogo() {

		driver.findElement(navAmazonLogo).click();

	}

	public void clickMenu() {

		driver.findElement(hamburgerMenu).click();

	}

}
