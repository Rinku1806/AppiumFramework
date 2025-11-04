package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;

public class FormPage {
	
	
	
	public FormPage(AndroidDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	
	
	@FindBy(id="com.androidsample.generalstore:id/nameField")
	private WebElement nameField;
	
	@FindBy(id="com.androidsample.generalstore:id/btnLetsShop")
	public WebElement LetShopButton;	
	
	@FindBy(xpath="//*[@text='Female']")
	public WebElement femaleOption;
	
	@FindBy(xpath="//*[@text='Albania']")
	public WebElement Albania;
	
	@FindBy(id="android:id/text1")
	private WebElement countrySelection;
	
	@FindBy(xpath="//*[@text='ADD TO CART']")
	public List<WebElement> addToCart;
	
	@FindBy(id="com.androidsample.generalstore:id/appbar_btn_cart")
	public WebElement Cart;	
	
	
	public WebElement getNameField()
	{
		System.out.println("trying to find the Name field");
		return nameField;
	}	

	public WebElement getcountryList() {
		System.out.println("Clicking on the dropdown to get the list");
		return countrySelection;
	}
	
}
