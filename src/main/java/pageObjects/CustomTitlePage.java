package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class CustomTitlePage {

	private AndroidDriver driver;

	public CustomTitlePage(AndroidDriver driver)

	{

		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);

	}

	public WebElement getLeftTextEditor() {
		
		return driver.findElement(AppiumBy.id("io.appium.android.apis:id/left_text_edit"));
	}
	
	public WebElement getRightTextEditor() {
		
		return driver.findElement(AppiumBy.id("io.appium.android.apis:id/right_text_edit"));
	}
	public WebElement getLeftTextButtom() {
		
		return driver.findElement(AppiumBy.id("io.appium.android.apis:id/left_text_button"));
	}
	public WebElement getRightButton() {
		
		return driver.findElement(AppiumBy.id("io.appium.android.apis:id/right_text_button"));
	}
	public WebElement getScreenMenu() {
		
		return driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"io.appium.android.apis:id/screen\")"));
	}
	
	
	
}
