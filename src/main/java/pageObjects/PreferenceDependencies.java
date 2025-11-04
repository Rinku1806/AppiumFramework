package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;

public class PreferenceDependencies {
	
	

	
	public PreferenceDependencies(AppiumDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(id="android:id/checkbox")
	public WebElement WifiCheckBox;
	
	@FindBy(xpath="//android.widget.ListView[@resource-id=\"android:id/list\"]/android.widget.LinearLayout[2]/android.widget.RelativeLayout")
	public WebElement WifiSettings;
	
	@FindBy(id="android:id/edit")
	public WebElement WifiPasswd;
	
	@FindBy(xpath = "//android.widget.Button[@resource-id=\"android:id/button1\"]")
	public WebElement OkButton;
	
}
