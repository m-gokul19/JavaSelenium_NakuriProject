package com.interfaceelement;

public interface LoginPageElement {

    String loginBtnID = "login_Layer";
    String userEmailXpath ="//input[contains(@aria-label,'Email ID / Username')]";
    String passwordXpath="//input[@type='password']";
    String signInToNakuriXpath ="//button[text()='Login']";
}
