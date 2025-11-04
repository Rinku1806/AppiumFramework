package app.page.tests;

import java.io.IOException;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import pageObjects.ActivityPage;
import pageObjects.AppPage;
import pageObjects.CustomTitlePage;
import pageObjects.DialogPage;
import pageObjects.FinishAffinityPage;
import pageObjects.FowardingPage;
import pageObjects.HomePage;
import pageObjects.IntentActivityPage;
import practise.AppiumFramework.base;
import resources.Utilities;

public class ActivityTests extends base {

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
		appPage.getActivity().click();
		;
		ActivityPage actpage = new ActivityPage(driver);
		actpage.getCustomTitle().click();
		CustomTitlePage custpage = new CustomTitlePage(driver);
		driver.navigate().back();

		driver.findElement(AppiumBy.id("io.appium.android.apis:id/left_text_edit")).click();

		driver.pressKey(new KeyEvent(AndroidKey.F));

		// Create finger input
		PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

		// Create a tap sequence at coordinates (x=85, y=1706)
		Sequence tap = new Sequence(finger, 1);
		tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 85, 1706));
		tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

		// Perform the tap
		driver.perform(Arrays.asList(tap));
		driver.navigate().back();
		driver.navigate().back();
		Thread.sleep(3000);
		actpage = new ActivityPage(driver);
		actpage.getDialog().click();

		// line below to be added in Dialogue Page

		DialogPage diapage = new DialogPage(driver);
		diapage.getAddContentButton().click();
		Assert.assertEquals(Utilities.verifyElementExists(diapage.ContentImage), true);
		diapage.getRemoveContentButton().click();
		Assert.assertEquals(Utilities.verifyElementExists(diapage.ContentImage), false);
		// Thread.sleep(3000);
		driver.navigate().back();

		actpage = new ActivityPage(driver);
		actpage.getFinishAffinity().click();

		FinishAffinityPage fapage = new FinishAffinityPage(driver);
		for (int i = 1; i <= 10; i++) {
			fapage = new FinishAffinityPage(driver);
			Thread.sleep(1000);
			fapage.NestButton.click();
		}
		fapage = new FinishAffinityPage(driver);
		fapage.FinishButton.click();

		actpage = new ActivityPage(driver);
		Assert.assertEquals(Utilities.verifyElementExists(actpage.getFinishAffinity()), true);

		if (service != null) {
			service.stop();
		}

	}

	@Test
	public void forwardingTest() throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		service = startServer();
		String Expected_Message = "Press back button and notice we don't see the previous activity.";
		String expected="Forwarding";
		
		AndroidDriver driver = capabilities("apiDemo");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		System.out.println("Reached here app opened");

		HomePage apphomePage = new HomePage(driver);
		apphomePage.getAppHome().click();
		AppPage appPage = new AppPage(driver);
		appPage.getActivity().click();

		ActivityPage actpage = new ActivityPage(driver);
		actpage.getForwarding().click();

		FowardingPage fwp = new FowardingPage(driver);
		fwp.Goforwarding.click();

		Assert.assertEquals(fwp.forwardingMessage.getText(), Expected_Message);

		driver.navigate().back();
		Thread.sleep(3000);
		actpage = new ActivityPage(driver);

		String actual = actpage.getForwarding().getText();
		Assert.assertEquals(actual, expected);
		
		actpage.getIntentActivityFlags().click();
		IntentActivityPage intentpage = new IntentActivityPage(driver);
		
		intentpage.IntentActivityFlgs.click();
		intentpage.Photos.click();
		intentpage.Newphoto.click();
		intentpage.Newphoto.click();
		intentpage.Newphoto.click();
		intentpage.Newphoto.click();
		
		WebElement photolist = driver.findElement(AppiumBy.id("android:id/list"));
		
		List<WebElement> photodetails = photolist.findElements(AppiumBy.className("android.widget.ImageView"));
		System.out.println(photodetails.size());
		
		
		
		
		if (service != null) {
			service.stop();
		}

	}

}
