package Testpkg;


import org.testng.annotations.Test;

import Basepkg.Baseclass;

public class Logouttest extends Baseclass {
	
	@Test(priority = 1)
    public void clickBackHomeBtn()
	{
        logout.clickBackHome();
    }

    @Test(priority = 2)
    public void logoutFromPage() 
    {
        logout.clickHamburgerMenu();
        logout.clickLogout();
    }

}
