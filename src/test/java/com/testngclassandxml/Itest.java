package com.testngclassandxml;

import com.baseclass.BaseClass;
import com.runnerClass.Retest;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Itest extends BaseClass {

    @BeforeMethod
    public void beforeMethod(){
        browserLaunch("chrome");
        openUrl("https://www.google.com/");

    }
    @AfterMethod
    public void afterMethod(){
        close("quit");

    }
    @Test(retryAnalyzer = Retest.class)
    public void testMethod(){
        String title = driver.getTitle();
        Assert.assertEquals(title,"Google");
    }
}
