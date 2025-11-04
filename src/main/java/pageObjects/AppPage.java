package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class AppPage {

	private AndroidDriver driver;

	public AppPage(AndroidDriver driver)

	{

		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);

	}

	public WebElement getAlertDialogs() {

		return driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"Alert Dialogs\")"));

	}

	public WebElement getActionBar() {

		return driver.findElement(AppiumBy.accessibilityId("Action Bar"));

	}

	public WebElement getActivity() {

		return driver.findElement(AppiumBy.accessibilityId("Activity"));

	}

}
