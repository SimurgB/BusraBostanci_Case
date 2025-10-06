package com.insider.test.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import javax.swing.*;
import java.time.Duration;
import java.util.Objects;

public class CareersPage {

    private final WebDriver driver;
    private static WebDriverWait wait;
    // --- Locators ---
    private By carrersPageText = By.linkText("Find your dream job");
    private final By locationsBlock = By.id("career-our-location");
    private final By teamsBlock = By.id("career-find-our-calling");
    private final By lifeAtInsiderBlock = By.xpath("//h2[normalize-space()='Life at Insider']");
    private final By filterMenu = By.id("filter-menu");
    private final By filterByLocation = By.id("filter-by-location");
    private final By filterByDepartment = By.id("filter-by-department");
    private final By comboboxByDepartment = By.xpath("//span[@role='combobox' and contains(@aria-labelledby, 'department')]");
    private final By qualityAssuranceOption = By.xpath("//li[@role='option' and normalize-space(text())='Quality Assurance']");
    private final By resultCareerPositionList = By.id("career-position-list");
    private final By viewRoleQA = By.xpath("//*[@id=\"jobs-list\"]/div/div/a");

    // --- Constructor ---
    public CareersPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isPageLoaded() {
        return Objects.requireNonNull(driver.getCurrentUrl()).contains("careers");
    }

    public boolean isLocationsVisible() {
        return isElementDisplayed(locationsBlock);
    }

    public boolean isTeamsVisible() {
        return isElementDisplayed(teamsBlock);
    }

    public boolean isLifeAtInsiderVisible() {
        return isElementDisplayed(lifeAtInsiderBlock);
    }

    public void goToFindJobs() {
        clickElement(carrersPageText);
        wait.until(ExpectedConditions.visibilityOfElementLocated(filterMenu));
    }

    public boolean isFilterMenuVisible() {
        return isElementDisplayed(filterMenu);
    }

    public boolean isFilterByLocationVisible() {
        return isElementDisplayed(filterByLocation);
    }

    public boolean isFilterByDepartmentVisible() {
        return isElementDisplayed(filterByDepartment);
    }

    public void listToQADepartmentJobs() {
        isElementDisplayed(comboboxByDepartment);
        clickElement(comboboxByDepartment);

        //Burada bug var sayfa yüklendiğinde ilk listeleme yapılmıyor, wait koymak istemedim
        if (!isElementDisplayed(qualityAssuranceOption)) {
            clickElement(comboboxByDepartment);
            clickElement(comboboxByDepartment);
        }

        isElementDisplayed(qualityAssuranceOption);
        clickElement(qualityAssuranceOption);
    }

    public boolean isCareersPositionListDisplayed() {
        return isElementDisplayed(resultCareerPositionList);
    }

    public void viewRoleQA() {
        moveToElement(viewRoleQA);
        clickElement(viewRoleQA);
    }

    public void switchApplicationFormPage() {
    for (String handle : driver.getWindowHandles()) {
        driver.switchTo().window(handle);
    }
    }

    private void moveToElement(By locator) {
        Actions actions = new Actions(driver);
        actions.moveToElement(driver.findElement(locator)).perform();
    }

    private boolean isElementDisplayed(By locator) {
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    private void clickElement(By locator) {
        driver.findElement(locator).click();
    }
}
