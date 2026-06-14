package jtklearn.pageobjects.locator;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class MyCoursePageLocator {

    @FindBy(css = ".nav-link-tab")
    public List<WebElement> courseTabs;

    @FindBy(css = ".card.custom-card")
    public List<WebElement> courseList;

    // A generic way to find the course title and progress inside a course card
    // We will handle this in actions using relative locators or xpath if needed
    @FindBy(xpath = "//h5[contains(@class, 'course-title')] | //div[contains(@class, 'course-title')]")
    public List<WebElement> courseTitles;

    // button 'Dalam Progress'
    @FindBy(xpath = "//*[@id='inprogress-tab']")
    public WebElement buttonTab;

    // informasi kusrsuspengolahan citra digital dalam card
    @FindBy(xpath = "/html/body/div/div/div/div/div[1]/div/div/div/div/div/div/h6")
    public WebElement h6PengolahanCitraDigital;
//card
    @FindBy(xpath = "//div[@class='card custom-card'][.//div[@aria-valuenow='20']]")
    public WebElement divPengolahanCitraDigitalFadal;
// progress bar
    @FindBy(xpath = "//div[@class='progress-bar-container'][.//div[@aria-valuenow='20']]")
    public WebElement divProgressContainer;

//    presentase
    @FindBy(xpath = "/html/body/div/div/div/div/div[1]/div/div/div/div/div/div/div/span")
    public WebElement spanProgressPercentage;

    // ====================================================================
    // Course Detail Page (setelah klik card Pengolahan Citra Digital)
    // ====================================================================

    @FindBy(xpath = "//h3")
    public WebElement h3PengolahanCitraDigital;

    @FindBy(xpath = "//div[@class='progress-bar-container']")
    public WebElement divProgressContainer2;
    
    
}
