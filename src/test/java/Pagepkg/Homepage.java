package Pagepkg;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;


public class Homepage {
	WebDriver driver;
	
    @FindBy(xpath = "//*[@id=\"header_container\"]/div[1]/div[2]/div")
    WebElement swagLabsText;
 
    @FindBy(xpath = "//*[@id=\"header_container\"]/div[2]/div/span/select")
    WebElement sortDropdown;
  
    @FindBy(xpath = "//button[contains(text(),'Add to cart')]")
    List<WebElement> addToCartButtons;

    public Homepage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
 
    public String getHomePageTitleText()
    {
        return swagLabsText.getText();
    }

    public void selectPriceLowToHigh() 
    {
        Select sel = new Select(sortDropdown);
        sel.selectByValue("lohi");
    }

    public void addAllProductsToCart() 
    {
        for (WebElement product : addToCartButtons)
        {
            product.click();
        }
    }
    


}
