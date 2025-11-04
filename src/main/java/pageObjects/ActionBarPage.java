package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class ActionBarPage {

	private AndroidDriver driver;

	public ActionBarPage(AndroidDriver driver)

	{

		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);

	}

	public WebElement getActionBarMechanics() {

		return driver.findElement(AppiumBy.accessibilityId("Action Bar Mechanics"));

	}
	
	public WebElement getActionBarTabs() {

		return driver.findElement(AppiumBy.accessibilityId("Action Bar Tabs"));

	}
	public WebElement getActionBarUsage() {

		return driver.findElement(AppiumBy.accessibilityId("Action Bar Usage"));

	}
	public WebElement getActionProvider() {

		return driver.findElement(AppiumBy.accessibilityId("Action Provider"));

	}
	public WebElement getDisplayOptions() {

		return driver.findElement(AppiumBy.accessibilityId("Display Options"));

	}
	

}
