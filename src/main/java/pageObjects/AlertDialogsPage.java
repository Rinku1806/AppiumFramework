package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class AlertDialogsPage {

	private AndroidDriver driver;

	public AlertDialogsPage(AndroidDriver driver)

	{

		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);

	}

	public WebElement OkCancelAlert() {

		return driver.findElement(
				AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"io.appium.android.apis:id/two_buttons\")"));

	}

	public WebElement CancelPrompt() {

		return driver.findElement(AppiumBy.xpath("//android.widget.Button[@resource-id=\"android:id/button2\"]"));

	}

	public WebElement longMessageAlert() {

		return driver.findElement(AppiumBy.accessibilityId("OK Cancel dialog with a long message"));

	}

	public WebElement longMessageValidationText() {
		return driver.findElement(AppiumBy.id("android:id/button3"));

	}

	public String longMessageAlertText() {
		return driver.findElement(AppiumBy.xpath("//android.widget.TextView[@resource-id='android:id/message']"))
				.getText();

	}

	public WebElement getProgressDialog() {

		return driver.findElement(AppiumBy.xpath("//android.widget.Button[@content-desc=\"Progress dialog\"]"));

	}

	public WebElement okToLongMessageAlert() {

		return driver.findElement(AppiumBy.xpath("//android.widget.Button[@resource-id=\"android:id/button1\"]"));
	}

	public String SingleChoiceList(String option) {

		return driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"" + option + "\")"))
				.getAttribute("checked");
		// new UiSelector().text("Map")

	}

	public WebElement getSingleChoiceList() {
		//
		return driver.findElement(AppiumBy.accessibilityId("Single choice list"));
	}

	public void selectSingleChoiceOption(String string) {
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"Traffic\")")).click();

	}

	public WebElement okToSingleChoiceOption() {
		return driver.findElement(AppiumBy.id("android:id/button1"));

	}
	
	public WebElement getTextEntryDialog(){
		
		return driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().resourceId(\"io.appium.android.apis:id/text_entry_button\")"));
	}
	
	public WebElement getUserEditBox() {
		return driver.findElement(
				AppiumBy.xpath("//android.widget.EditText[@resource-id=\"io.appium.android.apis:id/username_edit\"]"));
	}
	
	public WebElement getPasscodeEditBox() {
		return driver.findElement(
				AppiumBy.xpath("//android.widget.EditText[@resource-id=\"io.appium.android.apis:id/password_edit\"]"));
	}
	
	public WebElement okToTextEntryBox() {
		return driver.findElement(AppiumBy.id("android:id/button1"));

	}
	

}
