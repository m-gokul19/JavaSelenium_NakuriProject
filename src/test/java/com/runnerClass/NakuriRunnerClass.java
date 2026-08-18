package com.runnerClass;

import com.baseclass.BaseClass;
import com.listener.ExtentReport_Test;
import com.listener.ITestListenerClass;
import com.pageobjectmanager.PageObjectManager;
import org.junit.After;
import org.testng.annotations.*;

import java.awt.*;
import java.io.IOException;

@Listeners(ITestListenerClass.class)
public class NakuriRunnerClass extends BaseClass {

    @BeforeTest
    public  void setProperties(){
        browserLaunch(PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("browser"));
        openUrl(PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("url"));
    }
    @Test
    public void loginPage() {
        ExtentReport_Test.extentTest.info("Naukri Web Application Testing");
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

    @AfterTest
    public  void terminateBrowser() throws InterruptedException {

        close("quit");
    }
    @BeforeSuite
    public void reportStart(){
        extendReportStart(PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("start"));
    }

    @AfterSuite
    public void reportEnd() throws IOException {
        extentReportTearDown(PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("end"));
    }


}
