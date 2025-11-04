package practise.AppiumFramework;

import java.io.IOException;
import java.net.MalformedURLException;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;

import pageObjects.CheckoutPage;
import pageObjects.FormPage;

public class Ecommerce_tc_4 extends base {

	@Test
	public void totalValidation() throws IOException, InterruptedException {
		
		service = startServer();
		AndroidDriver driver = capabilities("GeneralStoreApp");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		FormPage formPage = new FormPage(driver);
		formPage.getNameField().sendKeys("hello");
		driver.hideKeyboard();		
		formPage.femaleOption.click();
		formPage.getcountryList().click();
		Utilities u = new Utilities(driver);
		formPage.Albania.click();             //driver.findElement(By.xpath("//*[@text='Albania']")).click();
		formPage.LetShopButton.click();
		formPage.addToCart.get(0).click();    //driver.findElements(By.xpath("//*[@text='ADD TO CART']")).get(0).click();
		formPage.addToCart.get(0).click(); 	  //driver.findElements(By.xpath("//*[@text='ADD TO CART']")).get(0).click();
		formPage.Cart.click();                //driver.findElement(By.id("com.androidsample.generalstore:id/appbar_btn_cart")).click();
		Thread.sleep(4000);
		CheckoutPage checkout = new CheckoutPage(driver);
		int count =  checkout.productList.size();        	//int count = driver.findElements(By.id("com.androidsample.generalstore:id/productPrice")).size();		
		double sum = 0;
		for (int i = 0; i < count; i++) {
			String amount1 = checkout.productList.get(i).getText();
			double amount = getAmount(amount1);
			sum = sum + amount;// 280.97+116.97.
		}
		System.out.println(sum + "sum of products");

		String total = checkout.totalAmount.getText();

		total = total.substring(1);
		double totalValue = Double.parseDouble(total);
		System.out.println(totalValue + "Total value of products");
		Assert.assertEquals(sum, totalValue);
		if (service != null) {
			service.stop();
		}

	}

	@BeforeTest
	public void killAllNodes() throws IOException, InterruptedException {
		// taskkill /F /IM node.exe
		Runtime.getRuntime().exec("taskkill /F /IM node.exe");
		Thread.sleep(3000);

	}

	public static double getAmount(String value) {
		value = value.substring(1);
		double amount2value = Double.parseDouble(value);
		return amount2value;

	}

}
