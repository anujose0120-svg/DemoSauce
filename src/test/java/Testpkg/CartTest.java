package Testpkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import Basepkg.Baseclass;

public class CartTest extends Baseclass {
	
	@Test(priority = 1)
    public void openCartPage()
	{
        cart.clickCartIcon();
    }

    @Test(priority = 2)
    public void verifyYourCartText() 
    {
        String text = cart.getYourCartText();

        Assert.assertEquals(text, "Your Cart");
    }

    @Test(priority = 3)
    public void clickCheckoutButton() 
    {
        cart.clickCheckout();
    }

}
