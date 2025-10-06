package com.insider.test.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    private final WebDriver driver;
    private final By acceptCookies = By.id("wt-cli-accept-all-btn");
    private final By insiderLogo = By.cssSelector("a.navbar-brand");
    private final By companyMenu = By.linkText("Company");
    private final By careersOption = By.linkText("Careers");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isHomePageDisplayed() {
        return driver.findElement(insiderLogo).isDisplayed();
    }

    public void acceptCookies() {
        driver.findElement(acceptCookies).click();
    }

    public void navigateToCareersPage() {
        driver.findElement(companyMenu).click();
        driver.findElement(careersOption).click();
    }
}
