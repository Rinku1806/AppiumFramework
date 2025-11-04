package pageObjects;

import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class AccessibilityNodeProviderPage {

	private AndroidDriver driver;

	public AccessibilityNodeProviderPage(AndroidDriver driver)

	{

		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);

	}

	public String getNodeProviderText() {
		String NodeProviderText = driver.findElement(AppiumBy.accessibilityId(
				"Enable TalkBack and Explore-by-touch from accessibility settings. Then touch the colored squares."))
				.getText();
		return NodeProviderText;

	}

}
