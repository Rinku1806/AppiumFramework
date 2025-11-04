package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class AccessibilitySettingsPage {

	private AndroidDriver driver;

	public AccessibilitySettingsPage(AndroidDriver driver)

	{

		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);

	}

	public WebElement getVolumeShortCut() {

		return driver.findElement(By.xpath(
				"//android.widget.TextView[@resource-id=\"android:id/title\" and @text=\"Volume key shortcut\"]"));
	}

	public WebElement getDownloadServices() {

		return driver.findElement(By.xpath(
				"//android.widget.TextView[@resource-id=\"android:id/title\" and @text=\"Downloaded services\"]"));
	}

	public WebElement getScreenReaders() {

		return driver.findElement(
				By.xpath("//android.widget.TextView[@resource-id=\"android:id/title\" and @text=\"Screen readers\"]"));
	}

	public WebElement getDisplay() {

		return driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"Display\")"));

	}

}
