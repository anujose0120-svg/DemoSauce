package Pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Logoutpage {
	WebDriver driver;

    @FindBy(xpath = "//*[@id=\"back-to-products\"]")
    WebElement backHomeBtn;

    @FindBy(xpath = "//*[@id=\"react-burger-menu-btn\"]")
    WebElement menuBtn;

    @FindBy(xpath = "//*[@id=\"logout_sidebar_link\"]")
    WebElement logoutBtn;

    public Logoutpage(WebDriver driver)
    {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

  
    public void clickBackHome()
    {
        backHomeBtn.click();
    }

    public void clickHamburgerMenu() 
    {
        menuBtn.click();
    }

    public void clickLogout() 
    {
        logoutBtn.click();
    }
	

    


}
