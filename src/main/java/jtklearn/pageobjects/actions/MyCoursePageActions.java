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
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));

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
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(
                "//div[contains(@class, 'card') and contains(@class, 'custom-card')]//*[contains(text(), '" + courseName + "')]"
            )));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public String getCourseProgress(String courseName) {
        WebElement cardElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//div[contains(@class, 'card') and contains(@class, 'custom-card')][.//*[contains(text(), '" + courseName + "')]]")
        ));
        return cardElement.getText().trim();
    }

    public int getCourseListSize() {
        wait.until(ExpectedConditions.visibilityOfAllElements(page.courseList));
        return page.courseList.size();
    }

    // ========================================================================
    // TC-FR-5.2 & TC-FR-5.3 — Tab Dalam Progres: Pengolahan Citra Digital
    // ========================================================================

    public boolean isPengolahanCitraCardVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOf(page.divPengolahanCitraDigitalFadal));
            return page.divPengolahanCitraDigitalFadal.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getPengolahanCitraCourseTitle() {
        wait.until(ExpectedConditions.visibilityOf(page.h6PengolahanCitraDigital));
        return page.h6PengolahanCitraDigital.getText().trim();
    }

    public String getPengolahanCitraProgressPercentage() {
        wait.until(ExpectedConditions.visibilityOf(page.spanProgressPercentage));
        return page.spanProgressPercentage.getText().trim();
    }

    public boolean isProgressBarVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOf(page.divProgressContainer));
            return page.divProgressContainer.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // ========================================================================
    // TC-FR-5.2 — Course Detail Page (setelah klik card)
    // ========================================================================

    public void clickPengolahanCitraCard() {
        wait.until(ExpectedConditions.elementToBeClickable(page.divPengolahanCitraDigitalFadal));
        page.divPengolahanCitraDigitalFadal.click();
    }

    public String getCourseDetailTitle() {
        wait.until(ExpectedConditions.visibilityOf(page.h3PengolahanCitraDigital));
        return page.h3PengolahanCitraDigital.getText().trim();
    }

    public boolean isCourseDetailProgressBarVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOf(page.divProgressContainer2));
            return page.divProgressContainer2.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
