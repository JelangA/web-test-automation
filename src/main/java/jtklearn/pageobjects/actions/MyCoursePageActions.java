package jtklearn.pageobjects.actions;

import jtklearn.pageobjects.locator.MyCoursePageLocator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MyCoursePageActions {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final MyCoursePageLocator page;

    public MyCoursePageActions(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        page = new MyCoursePageLocator();
        PageFactory.initElements(driver, page);
    }

    public void clickTab(String tabName) {
        wait.until(ExpectedConditions.visibilityOfAllElements(page.courseTabs));
        for (WebElement tab : page.courseTabs) {
            if (tab.getText().trim().equalsIgnoreCase(tabName)) {
                tab.click();
                return;
            }
        }
        throw new RuntimeException("Tab " + tabName + " tidak ditemukan");
    }

    public boolean isCoursePresent(String courseName) {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[contains(@class, 'card') and contains(@class, 'custom-card')]//*[contains(text(), '" + courseName + "')]")));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public String getCourseProgress(String courseName) {
        // Find the card containing the course name
        WebElement cardElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//div[contains(@class, 'card') and contains(@class, 'custom-card')][.//*[contains(text(), '" + courseName + "')]]")
        ));
        
        // Return the entire text of the card, which will contain the progress (e.g., "100%")
        return cardElement.getText().trim();
    }
}
