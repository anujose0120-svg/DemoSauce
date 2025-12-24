package Pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class Checkoutpage {
	WebDriver driver;
	
    @FindBy(xpath = "//*[@id=\"header_container\"]/div[2]/span")
    WebElement checkoutInfoText;

    @FindBy(name = "firstName")
    WebElement firstName;

    @FindBy(name = "lastName")
    WebElement lastName;

    @FindBy(name = "postalCode")
    WebElement postalCode;

    @FindBy(xpath = "//*[@id=\"continue\"]")
    WebElement continueBtn;

    @FindBy(xpath = "//*[@id=\"finish\"]")
    WebElement finishBtn;

    public Checkoutpage(WebDriver driver) 
    {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

   
    public String getHeaderText() 
    {
        return checkoutInfoText.getText();
    }

    public void fillForm(String fname, String lname, String zip)
    {
        firstName.sendKeys(fname);
        lastName.sendKeys(lname);
        postalCode.sendKeys(zip);
    }

    public void clickContinue() 
    {
        continueBtn.click();
    }

    public void clickFinish()
    {
        finishBtn.click();
    }

    

}


