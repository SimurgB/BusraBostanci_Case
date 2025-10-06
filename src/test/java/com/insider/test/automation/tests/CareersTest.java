package com.insider.test.automation.tests;

import com.insider.test.automation.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CareersTest extends BaseTest {
    @Test(description = "Verify Careers Page Sections")
    public void verifyCareersPageSections() {
        HomePage homePage = new HomePage(driver);
        Assert.assertTrue(homePage.isHomePageDisplayed(), "Home page not displayed.");

        homePage.navigateToCareersPage();
        homePage.acceptCookies();

        CareersPage careersPage = new CareersPage(driver);
        Assert.assertTrue(careersPage.isPageLoaded(), "Careers page not loaded.");
        Assert.assertTrue(careersPage.isLocationsVisible(), "Locations block missing.");
        Assert.assertTrue(careersPage.isTeamsVisible(), "Teams block missing.");
        Assert.assertTrue(careersPage.isLifeAtInsiderVisible(), "Life at Insider block missing.");

        careersPage.goToFindJobs();
        Assert.assertTrue(careersPage.isFilterMenuVisible(), "Filter Menu is not displayed.");
        Assert.assertTrue(careersPage.isFilterByLocationVisible(), "Location filter is not displayed.");
        Assert.assertTrue(careersPage.isFilterByDepartmentVisible(), "Department filter is not displayed.");

        careersPage.listToQADepartmentJobs();
        Assert.assertTrue(careersPage.isCareersPositionListDisplayed(), "Career position list is not displayed.");
        careersPage.viewRoleQA();
        careersPage.switchApplicationFormPage();

        ApplicationFormPage applicationFormPage= new ApplicationFormPage(driver);
        applicationFormPage.isPageLoaded();
        applicationFormPage.isOnCorrectPage();
        applicationFormPage.doesJobTitleContain();
    }
}
