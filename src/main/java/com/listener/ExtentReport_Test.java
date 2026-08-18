package com.listener;

import com.aventstack.extentreports.ExtentTest;
import com.baseclass.BaseClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;
public class ExtentReport_Test {

    public static ExtentTest extentTest;

    @BeforeSuite
    public void extentTestreportStartup(){

        BaseClass base = new BaseClass();
        base.extendReportStart("test-output/ExtentReport.html");
        extentTest = BaseClass.extentReports.createTest("Naukri Test");
    }

    @AfterSuite
    public void extentTestreportEnd(){
        BaseClass.extentReports.flush();

    }
}