package com.listener;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.baseclass.BaseClass;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.Listeners;

//@Listeners(ITestListenerClass.class)
public class ITestListenerClass extends  BaseClass implements ITestListener{

    @Override
    public void onTestStart(ITestResult result){
        ExtentReport_Test.extentTest = BaseClass.extentReports.createTest(result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result){
        try{
            ExtentReport_Test.extentTest.pass(result.getMethod().getMethodName()+" : "+"TEST PASS", MediaEntityBuilder.createScreenCaptureFromPath(takeScreenShot()).build());

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void onTestFailure(ITestResult result){
        try{
            ExtentReport_Test.extentTest.fail(result.getMethod().getMethodName()+" : "+"TEST FAILED", MediaEntityBuilder.createScreenCaptureFromPath(takeScreenShot()).build());

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
