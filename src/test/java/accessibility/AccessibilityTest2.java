package accessibility;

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
import pageObjects.AccessibilitySettingsPage;
import pageObjects.HomePage;
import practise.AppiumFramework.base;

public class AccessibilityTest2 extends base {

	
	@Test
	public void nodeQueryingTableTest() throws IOException, InterruptedException {
		// TODO Auto-generated method stub

		List<String> ExpectedItems = List.of("Take out Trash","Do Laundry", "Conquer World", "Nap","Do Taxes", "Abolish IRS","Tea with Aunt Sharon");
		
			service = startServer();

			AndroidDriver driver = capabilities("apiDemo");
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			System.out.println("Reached here app opened");

			HomePage apphomePage = new HomePage(driver);
			apphomePage.getAccessibilityHome().click();
			AccessibilityPage accesspage = new AccessibilityPage(driver);
			accesspage.getAccessibilityNodeQuerying().click();
			AccessibilityNodeQueryingPage queryPage = new AccessibilityNodeQueryingPage(driver);
			
			int listCount = queryPage.getCheckTable().size();

			for (int i = 0; i < listCount; i++) {

				Assert.assertEquals(queryPage.getCheckTable().get(i), ExpectedItems.get(i));

			}

			if (service != null) {
				service.stop();
			}

	}
	
	@Test
	public void SettingsPageTest() throws IOException, InterruptedException {
		// TODO Auto-generated method stub	
		
			service = startServer();

			AndroidDriver driver = capabilities("apiDemo");
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			System.out.println("Reached here app opened");

			HomePage apphomePage = new HomePage(driver);
			apphomePage.getAccessibilityHome().click();
			AccessibilityPage accesspage = new AccessibilityPage(driver);
			accesspage.getAccessibilityNodeQuerying().click();
			AccessibilityNodeQueryingPage queryPage = new AccessibilityNodeQueryingPage(driver);
			queryPage.getImageButton().click();
			Thread.sleep(4000);
			AccessibilitySettingsPage settingspage = new AccessibilitySettingsPage(driver);
			Assert.assertEquals(settingspage.getDisplay().getText(), "Display");
			Assert.assertEquals(settingspage.getDownloadServices().getText(), "Downloaded services");
			Assert.assertEquals(settingspage.getScreenReaders().getText(), "Screen readers");
			Assert.assertEquals(settingspage.getVolumeShortCut().getText(), "Volume key shortcut");


			if (service != null) {
				service.stop();
			}

	}

}
