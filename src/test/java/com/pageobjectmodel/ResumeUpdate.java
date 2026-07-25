package com.pageobjectmodel;


import com.baseclass.BaseClass;
import com.interfaceelement.resumeUploadElement;
import com.pageobjectmanager.PageObjectManager;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import static com.interfaceelement.profileUpdateElement.profilePartialLinkText;

public class ResumeUpdate extends BaseClass implements resumeUploadElement {

    @FindBy(partialLinkText =profilePartialLinkText )
    private static WebElement profileComplete;

    @FindBy(xpath = resumeUploadXpath)
    private static WebElement uploadResume;


    public ResumeUpdate() {
        PageFactory.initElements(driver,this);
    }

    public static void resumeUpdate() throws InterruptedException {
        explicit(20,uploadResume,"elementtobevisible");
        clickEle(uploadResume);
        Thread.sleep(5000);
        fileUpload(PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("resumePath"));
    }
}
