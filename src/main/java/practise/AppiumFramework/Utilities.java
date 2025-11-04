package practise.AppiumFramework;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.AppiumBy;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Utilities {
	AndroidDriver  driver;

	public Utilities(AndroidDriver driver)
	{
		this.driver=driver;
	}

	
	public void scrollToText(String text) throws InterruptedException
	{
	   
		
		
		Thread.sleep(4000);
		//driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text("+text+"))")).click();
		//driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(" + text + ")")).click();
		
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement element = wait.until(
		    ExpectedConditions.visibilityOfElementLocated(
		        AppiumBy.androidUIAutomator("new UiSelector().text(\"Albania\")")
		    )
		);
		driver.findElement(
			    AppiumBy.androidUIAutomator(
			        "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text(\"Albania\"))"
			    )
			);
		
	     
	}
}
