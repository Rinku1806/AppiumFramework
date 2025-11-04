package practise.AppiumFramework;

import java.io.IOException;
import java.time.Duration;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import pageObjects.HomePage;
import pageObjects.PreferenceDependencies;
import pageObjects.Preferences;

public class ApiDemoTest extends base {

	@Test(dataProvider = "InputData", dataProviderClass = TestData.class)
	public void apiDemoTest(String input) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		service = startServer();

		AndroidDriver driver = capabilities("apiDemo");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		System.out.println("Reached here app opened");

		
		HomePage apphomePage = new HomePage(driver);

		
		apphomePage.getPreferenceHome().click();
		Preferences prefPage=new Preferences(driver);
		prefPage.Pdependencies.click();
		PreferenceDependencies prefDepend = new PreferenceDependencies(driver);
		prefDepend.WifiCheckBox.click();
		prefDepend.WifiSettings.click();
		prefDepend.WifiPasswd.sendKeys(input);
		prefDepend.OkButton.click();


		//driver.findElement(By.xpath("//android.widget.TextView[@content-desc=\"Preference\"]")).click();
		//driver.findElement(By.xpath("//android.widget.TextView[@content-desc=\"3. Preference dependencies\"]")).click();
		//driver.findElement(By.id("android:id/checkbox")).click();
		//driver.findElement(By.xpath("//android.widget.ListView[@resource-id=\"android:id/list\"]/android.widget.LinearLayout[2]/android.widget.RelativeLayout")).click();
		//driver.findElement(By.id("android:id/edit")).sendKeys(input);
		//driver.findElement(By.xpath("//android.widget.Button[@resource-id=\"android:id/button1\"]")).click();
		if(service != null) {
		service.stop();
		}

	}

}
