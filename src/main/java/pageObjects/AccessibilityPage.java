package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class AccessibilityPage {

	private AndroidDriver driver;

	public AccessibilityPage(AndroidDriver driver)

	{

		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);

	}
	
	public WebElement getAccessibilityNodeProvider() {	
		
		return driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"Accessibility Node Provider\")"));

	}
	
	public WebElement getAccessibilityNodeQuerying() {	
		
		return driver.findElement(AppiumBy.accessibilityId("Accessibility Node Querying"));

	}
	
	
	
	
	

	public List<WebElement> getAccessibilityList() {
		WebElement accessibilityElement = driver
				.findElement(AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"android:id/list\")"));
		List<WebElement> itemList = accessibilityElement.findElements(By.className("android.widget.TextView"));

		return itemList;

	}
	
	
	

}
