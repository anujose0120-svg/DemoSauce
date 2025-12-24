package Testpkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import Basepkg.Baseclass;

public class Checkouttest extends Baseclass{
	
	 @Test(priority = 1)
	    public void verifyCheckoutPageTitle() 
	 {
	        String text = checkout.getHeaderText();
	        Assert.assertEquals(text, "Checkout: Your Information");
	    }

	    @Test(priority = 2)
	    public void fillCheckoutInformation() 
	    {
	        checkout.fillForm("John", "Jacob", "686633");
	    }

	    @Test(priority = 3)
	    public void clickContinueButton()
	    {
	        checkout.clickContinue();
	    }

	    @Test(priority = 4)
	    public void clickFinishButton() 
	    {
	        checkout.clickFinish();
	    }

}
