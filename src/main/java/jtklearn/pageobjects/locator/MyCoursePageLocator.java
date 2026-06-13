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
}
