package amazonpages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage extends BasePage {

	public ProductPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	JavascriptExecutor js = (JavascriptExecutor) driver;

	private By selectQuantityDropdownBtn = By.id("selectQuantity");
	private By addToCart = By.id("add-to-cart-button");
	private By proceedToRetailCheckout = By.name("proceedToRetailCheckout");
	private By productDetailsLink = By
			.xpath("//div[@id='productOverview_feature_div']//span[contains(text(),'See more')]");

	private By digitalStorageCapacity = By
			.xpath("//span[text()='Digital Storage Capacity']/parent::td/following-sibling::td/span");
	private By hardDiskInterface = By
			.xpath("//span[text()='Hard Disk Interface']/parent::td/following-sibling::td/span");
	private By connectivityTech = By
			.xpath("//span[text()='Connectivity Technology']/parent::td/following-sibling::td/span");
	private By brand = By.xpath("//span[text()='Brand']/parent::td/following-sibling::td/span");
	private By specialFeature = By.xpath("//span[text()='Special Feature']/parent::td/following-sibling::td/span");
	private By formFactor = By.xpath("//span[text()='Hard Disk Form Factor']/parent::td/following-sibling::td/span");
	private By description = By.xpath("//span[text()='Hard Disk Description']/parent::td/following-sibling::td/span");
	private By compatibleDevices = By
			.xpath("//span[text()='Compatible Devices']/parent::td/following-sibling::td/span");
	private By installationType = By.xpath("//span[text()='Installation Type']/parent::td/following-sibling::td/span");
	private By color = By.xpath("//span[text()='Color']/parent::td/following-sibling::td/span");

	public void selectCapacity(String capacity) {

		driver.findElement(By.xpath(
				"//span[contains(text(),'Capacity selection')]/following-sibling::div/ul//li//span[contains(text(),'"
						+ capacity + "')]/ancestor::span[@id='size_name_0']"))
				.click();

	}

	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));

	public void seeMoreDetails() {

		int retry = 2;
		while (retry > 0) {
			try {
				WebElement productDetailsLinkEle = driver.findElement(productDetailsLink);
				js.executeScript("arguments[0].scrollIntoView(true)", productDetailsLinkEle);
				js.executeScript("arguments[0].click();", productDetailsLinkEle);
				break;

			} catch (Exception e) {
				e.getMessage();
				retry--;
			}
		}
	}

	public String getDigitalStorageCapacity() {

		return driver.findElement(digitalStorageCapacity).getText().trim();
	}

	public String getHardDiskInterface() {
		return driver.findElement(hardDiskInterface).getText().trim();
	}

	public String getConnectivityTech() {
		return driver.findElement(connectivityTech).getText().trim();
	}

	public String getBrand() {
		return driver.findElement(brand).getText().trim();
	}

	public String getSpecialFeature() {
		return driver.findElement(specialFeature).getText().trim();
	}

	public String getFormFactor() {
		return driver.findElement(formFactor).getText().trim();
	}

	public String getDescription() {
		return driver.findElement(description).getText().trim();
	}

	public String getCompatibleDevices() {
		return driver.findElement(compatibleDevices).getText().trim();
	}

	public String getInstallationType() {
		return driver.findElement(installationType).getText().trim();
	}

	public String getColor() {
		return driver.findElement(color).getText().trim();
	}

	public void selectQuantity(String quantity) {

		js.executeScript("window.scrollTo(0,0);");

		WebElement quantityDropDownBtnEle = driver.findElement(selectQuantityDropdownBtn);
		quantityDropDownBtnEle.click();

		WebElement quantityEle = driver.findElement(By.xpath("//a[text()='" + quantity + " ']"));

		quantityEle.click();

	}

	public void addToCart() {
		js.executeScript("window.scrollTo(0,0);");

		driver.findElement(addToCart).click();

	}

	public void proceedToCheckout() {

		driver.findElement(proceedToRetailCheckout).click();

	}

}
