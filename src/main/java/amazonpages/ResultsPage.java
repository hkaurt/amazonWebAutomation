package amazonpages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ResultsPage extends CommonPage {

	public ResultsPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	public void clickOnProduct(String productName) {
		
		WebElement productEle = driver.findElement(By.xpath("//span[contains(text(),'" + productName + "')]"));

			JavascriptExecutor js = (JavascriptExecutor) driver;

			js.executeScript("arguments[0].scrollIntoView(true);", productEle);

			js.executeScript("arguments[0].click();",productEle);
		
	}
}
