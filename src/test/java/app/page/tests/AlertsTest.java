package app.page.tests;

import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import pageObjects.AccessibilityNodeProviderPage;
import pageObjects.AccessibilityNodeQueryingPage;
import pageObjects.AccessibilityPage;
import pageObjects.AlertDialogsPage;
import pageObjects.AppPage;
import pageObjects.HomePage;
import practise.AppiumFramework.base;

public class AlertsTest extends base {

	@Test
	public void accessibility() throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		service = startServer();
		
		String Expected_Content = "Plloaso mako nuto siwuf cakso dodtos";

		AndroidDriver driver = capabilities("apiDemo");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		System.out.println("Reached here app opened");

		HomePage apphomePage = new HomePage(driver);
		apphomePage.getAppHome().click();
		AppPage appPage = new AppPage(driver);
		appPage.getAlertDialogs().click();;
		AlertDialogsPage alertPage = new AlertDialogsPage(driver);
		Thread.sleep(4000);
		alertPage.OkCancelAlert().click();
		Thread.sleep(4000);		
		alertPage.CancelPrompt().click();
		Thread.sleep(2000);	
		alertPage.longMessageAlert().click();
		Thread.sleep(2000);	
		Assert.assertEquals(alertPage.longMessageAlertText().contains(Expected_Content),true);
		Thread.sleep(2000);	
		alertPage.okToLongMessageAlert().click();
		Thread.sleep(2000);
		
		// Progress Alert 
		
		alertPage.getProgressDialog().click();
		Thread.sleep(5000);
		alertPage.getSingleChoiceList().click();
		alertPage.selectSingleChoiceOption("Traffic");		
		Assert.assertEquals(alertPage.SingleChoiceList("Traffic"),"true");
		
		alertPage.okToSingleChoiceOption().click();
		Thread.sleep(1000);
		
		alertPage.getTextEntryDialog().click();
		
		alertPage.getUserEditBox().sendKeys("username");
		alertPage.getPasscodeEditBox().sendKeys("passcode");;
		alertPage.okToTextEntryBox().click();
		

		if (service != null) {
			service.stop();
		}

	}

}
