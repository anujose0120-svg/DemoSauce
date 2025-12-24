package Testpkg;

import org.testng.annotations.Test;

import Basepkg.Baseclass;

public class Logintest extends Baseclass {
	
	@Test
    public void loginTest() throws Exception
    {
        login.setValues("standard_user","secret_sauce");
        login.clickLogin();
    }

}
