package Pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpage {
	WebDriver driver;
	
    @FindBy(xpath = "//*[@id=\"user-name\"]")
    WebElement username;

    @FindBy(xpath = "//*[@id=\"password\"]")
    WebElement password;

    @FindBy(xpath = "//*[@id=\"login-button\"]")
    WebElement loginBtn;

   
    public Loginpage(WebDriver driver)
    {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void setValues(String uname, String pwd) 
    {
        username.sendKeys(uname);
        password.sendKeys(pwd);
       
    }
    public void clickLogin() throws Exception 
    {
        loginBtn.click();
        Thread.sleep(2000);
}
}
