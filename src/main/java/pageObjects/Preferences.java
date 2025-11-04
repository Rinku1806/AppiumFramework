package pageObjects;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class Preferences {
	
	
	
	
	public Preferences(AppiumDriver driver)
	{
		
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(xpath="//android.widget.TextView[@content-desc=\"3. Preference dependencies\"]")
	public WebElement Pdependencies;	
	
}
