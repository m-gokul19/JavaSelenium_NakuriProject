package com.pageobjectmanager;

import com.pageobjectmodel.LoginPage;
import com.pageobjectmodel.ResumeHeadLineUpdate;
import com.pageobjectmodel.ResumeUpdate;
import com.pageobjectmodel.ProfileUpdatePage;
import com.utility.FileReaderManager;

public class PageObjectManager {

    private  LoginPage  loginPage;
    private  FileReaderManager fileReaderManager;
    public static PageObjectManager pageObjectManager;
    public static ResumeUpdate profilePage;
    private static ProfileUpdatePage profileUpdatePage;
    private static ResumeUpdate resumeUpdate;
    private static ResumeHeadLineUpdate resumeHeadLineUpdate;

    public static ResumeHeadLineUpdate getResumeHeadLineUpdate() {
        if(resumeHeadLineUpdate == null){
            resumeHeadLineUpdate = new ResumeHeadLineUpdate();
        }
        return resumeHeadLineUpdate;
    }

    public static ResumeUpdate getResumeUpdate() {
        if(resumeUpdate == null){
            resumeUpdate = new ResumeUpdate();
        }
        return resumeUpdate;
    }

    public static ProfileUpdatePage getProfileUpdatePage() {
        if(profileUpdatePage == null){
            profileUpdatePage = new ProfileUpdatePage();
        }
        return profileUpdatePage;
    }

    public static ResumeUpdate getProfilePage() {
        if(profilePage == null){
            profilePage = new ResumeUpdate();
        }
        return profilePage;
    }

    public  LoginPage getLoginPage() {
        if(loginPage==null){
            loginPage = new LoginPage();
        }
        return loginPage;
    }
    public  FileReaderManager getFileReaderManager() {
        if(fileReaderManager==null){
            fileReaderManager = new FileReaderManager();
        }
        return fileReaderManager;
    }

    public static  PageObjectManager getPageObjectManager() {
        if(pageObjectManager==null){
            pageObjectManager=new PageObjectManager();
        }
        return pageObjectManager;
    }

}
