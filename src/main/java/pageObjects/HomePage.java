package pageObjects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
public class HomePage {

	
	private AndroidDriver driver;
	
	public HomePage(AndroidDriver driver)
	
	{
		//PageFactory.initElements(driver, this);
		//initElements(new AppiumFieldDecorator(appDriver), this); instead of PageFactory.initElements(appDriver, this);
		this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);

	}	
	
	//@AppiumBy(xpath = "//android.widget.TextView[@content-desc=\"Preference\"]")
	//public WebElement Preference;	
	
	
	
	public WebElement getAccessibilityHome() {
        return driver.findElement(AppiumBy.accessibilityId("Accessibility"));
    }
	
	public WebElement getPreferenceHome() {
        return driver.findElement(AppiumBy.xpath("//android.widget.TextView[@content-desc=\"Preference\"]"));
    }
	
	
	public WebElement getAppHome() {
        return driver.findElement(AppiumBy.xpath("//android.widget.TextView[@content-desc=\"App\"]"));
    }
	
	
	
	
}
