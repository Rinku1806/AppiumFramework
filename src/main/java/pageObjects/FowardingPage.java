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

public class FowardingPage {

	private AndroidDriver driver;

	public FowardingPage(AndroidDriver driver)

	{

		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);

	}
	
	
	@AndroidFindBy(id = "io.appium.android.apis:id/go")
	public WebElement Goforwarding;
	
	@AndroidFindBy(accessibility = "Press back button and notice we don't see the previous activity.")
	public WebElement forwardingMessage;
	
	
	


}
