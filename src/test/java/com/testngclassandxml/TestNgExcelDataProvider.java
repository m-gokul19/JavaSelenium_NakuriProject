package com.testngclassandxml;

import com.baseclass.BaseClass;
import com.utility.ExcelUtiltity;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class TestNgExcelDataProvider extends BaseClass {
    @DataProvider(name = "dataProviderMethod")
    public Object[][] dataProviderMethod(){
        String filePath = System.getProperty("user.dir")+"\\src\\test\\resources\\TestData.xlsx";
        String sheetName ="data";

        return ExcelUtiltity.getExcelData(filePath,sheetName);
    }

    @Test(dataProvider = "dataProviderMethod")
    public void testMethod(String username,String password){
        browserLaunch("chrome");
        openUrl("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        implicitWait(30);
        findElement("//input[@name='username']").sendKeys(username);
        findElement("//input[@name='password']").sendKeys(password);
        findElement("//button[@type='submit']").click();
        System.out.println("userName :"+username +"| password :"+password);

    }
}
