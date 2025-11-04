package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class ActionBarTabs {

	private AndroidDriver driver;

	public ActionBarTabs(AndroidDriver driver)

	{

		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);

	}

	public WebElement getAddTab() {

		return driver.findElement(
				AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"io.appium.android.apis:id/btn_add_tab\")"));
	}

	public WebElement getRemoveTab() {

		return driver.findElement(AppiumBy
				.androidUIAutomator("new UiSelector().resourceId(\"io.appium.android.apis:id/btn_remove_tab\")"));
	}

	public WebElement getToggleTabs() {

		return driver.findElement(AppiumBy
				.androidUIAutomator("new UiSelector().resourceId(\"io.appium.android.apis:id/btn_toggle_tabs\")"));
	}

	public WebElement getRemoveAllTabs() {

		return driver.findElement(AppiumBy.id("io.appium.android.apis:id/btn_remove_all_tabs"));
	}
	
	public WebElement getToTabById(String num ) {
		
		return driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\""+ "TAB "+ num +"\")"));
	}

	public String getTabText(String num) {
		getToTabById(num).click();
		return driver.findElement(AppiumBy.id("io.appium.android.apis:id/text")).getText();
		
		
	}
	
}
