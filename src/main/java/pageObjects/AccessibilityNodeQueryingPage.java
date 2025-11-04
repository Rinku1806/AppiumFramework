package pageObjects;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class AccessibilityNodeQueryingPage {

	private AndroidDriver driver;

	public AccessibilityNodeQueryingPage(AndroidDriver driver)

	{

		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);

	}

	public String getNodeQueryingText() {
		String NodeQueryText = driver.findElement(AppiumBy.xpath("//*[contains(@text, 'Enable QueryBack')]")).getText();
		return NodeQueryText;

	}

	public WebElement CheckTable() {

		return driver.findElement(By.id("android:id/list"));
	}
	
	public WebElement getImageButton() {

		return driver.findElement(By.xpath("//android.widget.ImageButton[@resource-id=\"io.appium.android.apis:id/button\"]"));
	}
	
	

	public List<String> getCheckTable() {
		List<String> itemlist = new ArrayList<String>();
		List<WebElement> checktable = CheckTable().findElements(By.className("android.widget.TextView"));
		System.out.println(checktable.size());
		for (WebElement x : checktable) {

			System.out.println(x.getText());
			itemlist.add(x.getText());
			//itemlist.add(x.getAttribute("content-desc"));
		}

		return itemlist;
	}

}
