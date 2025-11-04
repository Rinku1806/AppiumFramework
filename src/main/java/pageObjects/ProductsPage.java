package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class ProductsPage {
	public ProductsPage(AndroidDriver driver)
	{
		//PageFactory.initElements(new AppiumFieldDecorator(driver), this);
		PageFactory.initElements(driver, this);
	}
	
	
	
	@FindBy(xpath="//android.widget.ImageButton[@resource-id=\"com.androidsample.generalstore:id/appbar_btn_cart\"]")
	public WebElement CartButton;
	
	@FindBy(xpath="(//android.widget.TextView[@resource-id='com.androidsample.generalstore:id/productAddCart'])[1]")		
	public WebElement FirstAdditionToCart;
	
	@FindBy(xpath="//android.widget.TextView[@resource-id='com.androidsample.generalstore:id/productAddCart' and @text='ADD TO CART']")
	public WebElement SecondAdditionToCart;
		
		
}
