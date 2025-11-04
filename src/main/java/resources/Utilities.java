package resources;

import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;

public class Utilities {

	public static boolean  verifyElementExists(WebElement element) {		
		
		try {
			element.getSize();			
		} catch (NoSuchElementException e) {
			return false;
		}
		return true;
		
	}

}
