package com.browserStack;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class FirstPage {

    WebDriver driver;

    // Constructor
    public FirstPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this); 
    }

    // WebElements using @FindBy
    @FindBy(xpath = "//span[normalize-space()='Apple']")
    private WebElement apple_vendor;

    @FindBy(xpath = "//span[normalize-space()='Samsung']")
    private WebElement samsung_vendor;
    
    @FindBy(xpath = "//span[normalize-space()='OnePlus']")
    private WebElement oneplus_vendor;
    
    @FindBy(id = "Sign In")
    public WebElement signIn;
    
    public void verifyVendorText() {
        Assert.assertEquals(oneplus_vendor.getText(), "OnePlus", "Text does not match!");
        Assert.assertEquals(apple_vendor.getText(), "Apple", "Text does not match!");
        Assert.assertEquals(samsung_vendor.getText(), "Samsung", "Text does not match!");
    }
    
    @FindBy(id="username")
    public WebElement username;
    
    @FindBy(xpath="//div[contains(text(),'Select Password')]")
    public WebElement password;


    
    @FindBy(id="login-btn")
    public WebElement loginButton;
    
    public void click(WebElement element) {
        element.click();
    }

    public void enterKeys(WebElement element,String someText){
        element.sendKeys(someText);
    }

   
   
}
