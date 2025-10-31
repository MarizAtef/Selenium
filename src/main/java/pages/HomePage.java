package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

   private WebDriver driver;
    //Locators-->pom
    @FindBy(linkText = "Form Authentication")
    private WebElement FormAuth;

    //constructor
    public HomePage(WebDriver driver)
    {
        PageFactory.initElements(driver,this);
    }
    //Methods
    public void clickFormAuth()
    {
        FormAuth.click();
    }





}
