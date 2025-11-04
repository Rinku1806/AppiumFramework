package accessibility;

import java.io.IOException;
import java.time.Duration;
import java.util.List;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import pageObjects.AccessibilityNodeProviderPage;
import pageObjects.AccessibilityNodeQueryingPage;
import pageObjects.AccessibilityPage;
import pageObjects.HomePage;
import practise.AppiumFramework.base;

public class AccessibilityTest extends base {

	List<String> ExpectedItems = List.of("Accessibility Node Provider", "Accessibility Node Querying",
			"Accessibility Service", "Custom View");

	@Test
	public void accessibility() throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		service = startServer();

		AndroidDriver driver = capabilities("apiDemo");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		System.out.println("Reached here app opened");

		HomePage apphomePage = new HomePage(driver);
		apphomePage.getAccessibilityHome().click();
		AccessibilityPage accesspage = new AccessibilityPage(driver);

		int listCount = accesspage.getAccessibilityList().size();

		for (int i = 0; i < listCount; i++) {

			Assert.assertEquals(accesspage.getAccessibilityList().get(i).getText(), ExpectedItems.get(i));

		}

		if (service != null) {
			service.stop();
		}

	}

	@Test
	public void nodeProviderTest() throws IOException, InterruptedException {
		// TODO Auto-generated method stub

		String ExpectedText = "Enable TalkBack and Explore-by-touch from accessibility settings. Then touch the colored squares.";

		service = startServer();

		AndroidDriver driver = capabilities("apiDemo");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		HomePage apphomePage = new HomePage(driver);
		apphomePage.getAccessibilityHome().click();
		AccessibilityPage accesspage = new AccessibilityPage(driver);
		accesspage.getAccessibilityNodeProvider().click();
		AccessibilityNodeProviderPage nodePage = new AccessibilityNodeProviderPage(driver);

		Assert.assertEquals(nodePage.getNodeProviderText(), ExpectedText);

		if (service != null) {
			service.stop();
		}

	}

	@Test
	public void nodeQueryingrTest() throws IOException, InterruptedException {
		// TODO Auto-generated method stub

		String ExpectedText = "1. Enable QueryBack (Settings -> Accessibility -> QueryBack)." + " \n"
				+ "\n2. Enable Explore-by-Touch (Settings -> Accessibility -> Explore by Touch)." + " \n"
				+ "\n3. Touch explore the list.";

		AndroidDriver driver = capabilities("apiDemo");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		HomePage apphomePage = new HomePage(driver);
		apphomePage.getAccessibilityHome().click();
		AccessibilityPage accesspage = new AccessibilityPage(driver);
		accesspage.getAccessibilityNodeQuerying().click();
		AccessibilityNodeQueryingPage queryPage = new AccessibilityNodeQueryingPage(driver);
		System.out.println(queryPage.getNodeQueryingText().length());
		System.out.println(ExpectedText.length());

		for (int i = 0; i < queryPage.getNodeQueryingText().length(); i++) {
			System.out.println(ExpectedText.charAt(i) + "," + queryPage.getNodeQueryingText().charAt(i));
			Assert.assertEquals(ExpectedText.charAt(i), queryPage.getNodeQueryingText().charAt(i));
		}

		Assert.assertEquals(queryPage.getNodeQueryingText(), ExpectedText);

		if (service != null) {
			service.stop();
		}

	}
	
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

}
