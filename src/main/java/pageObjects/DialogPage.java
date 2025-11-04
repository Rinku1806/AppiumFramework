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

public class DialogPage {

	private AndroidDriver driver;

	public DialogPage(AndroidDriver driver)

	{

		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);

	}
	
	
	@AndroidFindBy(xpath="//android.widget.LinearLayout[@resource-id='io.appium.android.apis:id/inner_content']/android.widget.ImageView")
	public WebElement ContentImage;
	
	public WebElement getAddContentButton() {

		return driver.findElement(AppiumBy.accessibilityId("Add content"));
	}

	public WebElement getRemoveContentButton() {

		return driver.findElement(AppiumBy.accessibilityId("Remove content"));
	}

	//public WebElement getContentImage() {

	//	return driver.findElement(AppiumBy.xpath(
	//			));
	//}

}
