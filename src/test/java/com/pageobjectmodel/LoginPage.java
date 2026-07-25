package com.pageobjectmodel;

import com.baseclass.BaseClass;
import com.interfaceelement.LoginPageElement;
import com.pageobjectmanager.PageObjectManager;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BaseClass implements LoginPageElement {

    @FindBy(id = loginBtnID)
    private static WebElement login;

    @FindBy(xpath = userEmailXpath)
    private static WebElement email;

    @FindBy(xpath = passwordXpath)
    private static WebElement password;

    @FindBy(xpath = signInToNakuriXpath)
    private static WebElement signIn;

    public LoginPage() {
        PageFactory.initElements(driver,this);
    }

    public static void login(){
        clickEle(login);
    }

    public static void LoginStarts(){
        clickEle(login);
        implicitWait(10);
        passValue(email, PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("email"));
        passValue(password, PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("password"));
        clickEle(signIn);


    }
}
