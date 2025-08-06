package amazonregressiontestsuite;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import amazonpages.CheckOutPage;
import amazonpages.CommonPage;
import amazonpages.ContinueShoppingPage;
import amazonpages.ProductPage;
import amazonpages.ResultsPage;
import amazonpages.SignInOrCreateAccountPage;
import amazonpages.SignInPage;
import amazonpagestest.BaseTest;
import manager.DriverManager;
import utils.ExcelUtils;

public class AddProductAndCheckoutAsValidUserTest extends BaseTest{

	
//	a. Open www.amazon.com/ or any other e-commerce website.
//	b. Login using a valid user. (Create a dummy user for testing purpose)

	@Test(dataProvider="amazonData")
	public void verifyValidUserSuccessfullySearchAddProductAndCheckout(String url, String username, String password, String searchTerm, String productName, String capacity, String quantity ) throws IOException, InterruptedException {

		
		DriverManager.getDriver().get(url);
		
		ContinueShoppingPage continueShoppingPage=new ContinueShoppingPage(DriverManager.getDriver());
		continueShoppingPage.clickContinueShoppingBtn();
		
		CommonPage commonPage=new CommonPage(DriverManager.getDriver());
		commonPage.clickToGoSignInPage();
		
		SignInOrCreateAccountPage signInCreateAccPage=new SignInOrCreateAccountPage(DriverManager.getDriver());
		signInCreateAccPage.enterEmail(username);
		
		signInCreateAccPage.clickContinue();
		
		SignInPage signInPage=new SignInPage(DriverManager.getDriver());
		signInPage.enterPassword(password);
		signInPage.clickSignIn();
		
//		c. Search for a product - Hard disks
		commonPage.searchforProduct(searchTerm);
		
//	    d. In the results, search for (If the below category does not work, search for any item that suits your understanding)
//		i. Example : Seagate Hard disks. (Any capacity)
//		f. If found, click on the record. (If not found, select any item that is available)
		ResultsPage resultsPage=new ResultsPage(DriverManager.getDriver());
		resultsPage.clickOnProduct(productName);

//		g. Select capacity (500 GB)
		ProductPage productPage=new ProductPage(DriverManager.getDriver());
		productPage.selectCapacity(capacity);		
		
//		h. View the product details – price, colour, etc...(Various parameters)
		
		productPage.seeMoreDetails();
		
		Assert.assertEquals(productPage.getDigitalStorageCapacity(),"2 TB");
		Assert.assertEquals(productPage.getHardDiskInterface(),"Serial ATA");
		Assert.assertEquals(productPage.getConnectivityTech(),"SATA");
		Assert.assertEquals(productPage.getBrand(),"Seagate");
		Assert.assertEquals(productPage.getSpecialFeature(),"Portable");
		Assert.assertEquals(productPage.getFormFactor(),"3.5 Inches");

//		i. Select quantity - 2
		productPage.selectQuantity(quantity);

//		j. Click on Add to cart
		productPage.addToCart();

//		k. Click on proceed to checkout
		productPage.proceedToCheckout();

//		l. Look for payment options..
		CheckOutPage checkOutPage = new CheckOutPage(DriverManager.getDriver());
		Assert.assertEquals(checkOutPage.getPaymentMethodText(),"Payment method");

//		m. Logout

		commonPage.clickAmazonLogo();
		commonPage.signOut();

//		n. Close the browser-BaseTest

	}
	
	@DataProvider(name = "amazonData")
	public Object[][] data() throws IOException {

		return ExcelUtils.fetchData("C:\\Users\\Manu\\eclipse-workspace\\TechnicalExercise\\amazon-automation-testing\\src\\test\\resources\\AmazonTestData.xlsx", "Data");

	}
	
}
