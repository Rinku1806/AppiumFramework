package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class ActivityPage {

	private AndroidDriver driver;

	public ActivityPage(AndroidDriver driver)

	{

		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);

	}

	public WebElement getAnimation() {
		
		return driver.findElement(AppiumBy.accessibilityId("Animation"));
	}
	
	public WebElement getCustomDialog() {
		
		return driver.findElement(AppiumBy.accessibilityId("Custom Dialog"));
	}
	public WebElement getCustomTitle() {
		
		return driver.findElement(AppiumBy.accessibilityId("Custom Title"));
	}
	public WebElement getDialog() {
		
		return driver.findElement(AppiumBy.accessibilityId("Dialog"));
	}
	public WebElement getFinishAffinity() {
		
		return driver.findElement(AppiumBy.accessibilityId("Finish Affinity"));
	}
	public WebElement getForwarding() {
		
		return driver.findElement(AppiumBy.accessibilityId("Forwarding"));
	}
	public WebElement getHelloWorld() {
		
		return driver.findElement(AppiumBy.accessibilityId("Hello World"));
	}
	public WebElement getIntentActivityFlags() {
		
		return driver.findElement(AppiumBy.accessibilityId("Intent Activity Flags"));
	}
	public WebElement getIntents() {
		
		return driver.findElement(AppiumBy.accessibilityId("Intents"));
	}
	public WebElement getPersistentState() {
		
		return driver.findElement(AppiumBy.accessibilityId("Persistent State"));
	}
	public WebElement getPresentation() {
		
		return driver.findElement(AppiumBy.accessibilityId("Presentation"));
	}
	public WebElement getPresentationwithMediaRouter() {
		
		return driver.findElement(AppiumBy.accessibilityId("Presentation with Media Router"));
	}	
	
}
