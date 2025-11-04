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
import pageObjects.ActionBarPage;
import pageObjects.ActionBarTabs;
import pageObjects.AlertDialogsPage;
import pageObjects.AppPage;
import pageObjects.HomePage;
import practise.AppiumFramework.base;

public class ActionBarTests extends base {

	@Test
	public void accessibility() throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		service = startServer();
		
		

		AndroidDriver driver = capabilities("apiDemo");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		System.out.println("Reached here app opened");

		HomePage apphomePage = new HomePage(driver);
		apphomePage.getAppHome().click();
		AppPage appPage = new AppPage(driver);
		appPage.getActionBar().click();		
		ActionBarPage acbpage = new ActionBarPage(driver);
		acbpage.getActionBarTabs().click();
		ActionBarTabs acbtabs = new ActionBarTabs(driver);
		acbtabs.getAddTab().click();
		acbtabs.getToggleTabs().click();		
		Assert.assertEquals(acbtabs.getTabText("0"), "Tab 0");
		acbtabs.getAddTab().click();
		Assert.assertEquals(acbtabs.getTabText("1"), "Tab 1");

		if (service != null) {
			service.stop();
		}

	}

}
