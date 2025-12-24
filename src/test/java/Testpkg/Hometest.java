package Testpkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import Basepkg.Baseclass;

public class Hometest extends Baseclass {
	
	@Test(priority = 1)
    public void verifySwagLabsTextPresent() 
	{      
        String actualText = home.getHomePageTitleText();
        Assert.assertEquals(actualText, "Swag Labs");
    }

    @Test(priority = 2)
    public void verifySwagLabsTextCorrect()
    {    	
        String actualText = home.getHomePageTitleText();

        Assert.assertTrue(actualText.equals("Swag Labs"), "Text does not match expected value");
    }

    @Test(priority = 3)
    public void selectLowToHighSorting() 
    {   	
        home.selectPriceLowToHigh();
    }

    @Test(priority = 4)
    public void addAllItemsToCart() 
    {   
        home.addAllProductsToCart();
    }
    
}


