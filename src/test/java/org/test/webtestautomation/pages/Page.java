package org.test.webtestautomation.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.List;

// page_url = http://localhost:3000/login
public class Page {
    @FindBy(xpath = "//*[@id='nipp']")
    public WebElement inputNipp;

    @FindBy(xpath = "//*[@id='password']")
    public WebElement inputPassword;
    
    

    public Page(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }
    
    
}