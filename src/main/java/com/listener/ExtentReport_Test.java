package com.listener;

import com.aventstack.extentreports.ExtentTest;
import com.baseclass.BaseClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

public class ExtentReport_Test {

    public static ExtentTest extentTest;

    @BeforeSuite
    public void extentTestreportStartup(){
        BaseClass base = new BaseClass() {

        };
        base.extendReportStart(null);
    }
    @AfterSuite
    public void extentTestreportEnd(){
        BaseClass base = new BaseClass() {

        };
        base.extendReportStart(null);
    }

}