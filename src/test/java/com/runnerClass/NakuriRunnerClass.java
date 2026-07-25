package com.runnerClass;

import com.baseclass.BaseClass;
import com.pageobjectmanager.PageObjectManager;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

import java.awt.*;

public class NakuriRunnerClass extends BaseClass {

    @BeforeSuite
    public static void setProperties(){
        browserLaunch(PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("browser"));
        openUrl(PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("url"));
    }
    @Test
    public static void loginPage() {
        PageObjectManager.getPageObjectManager().getLoginPage().LoginStarts();
    }
    @Test(dependsOnMethods = "loginPage")
    public static void profileUpdatePage() throws AWTException, InterruptedException {
        PageObjectManager.getPageObjectManager().getProfileUpdatePage().updateProfile();
    }

    @Test(dependsOnMethods = "profileUpdatePage")
    public static void resumeUpdate() throws InterruptedException {
        PageObjectManager.getPageObjectManager().getResumeUpdate().resumeUpdate();
    }

    @Test(dependsOnMethods = "resumeUpdate")
    public static void resumeHeadLineUpdatePage() throws InterruptedException {
        PageObjectManager.getPageObjectManager().getResumeHeadLineUpdate().updateResumeHeadLine();
    }
    @AfterSuite
    public static void terminateBrowser() throws InterruptedException {
        close("quit");
    }

}
