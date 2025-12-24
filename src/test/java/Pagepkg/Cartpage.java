package Pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Cartpage {
	
	WebDriver driver;
	
    @FindBy(xpath = "//*[@id=\"shopping_cart_container\"]/a")
    WebElement cartIcon;

    @FindBy(xpath = "//*[@id=\"header_container\"]/div[2]/span")
    WebElement yourCartText;

    @FindBy(xpath = "//*[@id=\"checkout\"]")
    WebElement checkoutBtn;

   
    public Cartpage(WebDriver driver) 
    {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

  
    public void clickCartIcon() 
    {
        cartIcon.click();
    }

    public String getYourCartText() 
    {
        return yourCartText.getText();
    }

    public void clickCheckout() 
    {
        checkoutBtn.click();
    }

   

}
