package com.insider.test.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Objects;

public class ApplicationFormPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private String role = "Quality Assurance";
    private final By jobTitleHeader = By.xpath("//h2");


    public ApplicationFormPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isPageLoaded() {
        WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(jobTitleHeader));
        return title.isDisplayed();
    }

    public boolean isOnCorrectPage() {
        String title = driver.getTitle().toLowerCase();
        return title.contains(role.toLowerCase());
    }

    public boolean doesJobTitleContain() {
        WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(jobTitleHeader));
        String actualTitle = title.getText().trim().toLowerCase();
        return actualTitle.contains(role.toLowerCase());
    }
}
