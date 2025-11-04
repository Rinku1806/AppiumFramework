package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class IntentActivityPage {

	private AndroidDriver driver;

	public IntentActivityPage(AndroidDriver driver)

	{

		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);

	}	
		
	@AndroidFindBy(uiAutomator = "new UiSelector().text(\"Intent Activity Flags\")")
	public WebElement IntentActivityFlgs;
	
	@AndroidFindBy(uiAutomator = "new UiSelector().text(\"08. Photos\")")
	public WebElement Photos;
	
	@AndroidFindBy(id = "io.appium.android.apis:id/add")	
	public WebElement Newphoto;
	

}
