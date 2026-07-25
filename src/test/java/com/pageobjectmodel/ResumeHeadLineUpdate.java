package com.pageobjectmodel;

import com.baseclass.BaseClass;
import com.interfaceelement.ResumeHeadLineElement;
import com.pageobjectmanager.PageObjectManager;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ResumeHeadLineUpdate extends BaseClass implements ResumeHeadLineElement {

    @FindBy(xpath = resumeHeadLineXpath)
    private static WebElement ResumeHeadLineBox;

    @FindBy(xpath = resumeHeadLineIconXpath)
    private static WebElement ResumeHeadLineIcon;

    @FindBy(id = resumeHeadLineUpdateID)
    private static WebElement ResumeInputBox;

    @FindBy(xpath = resumeSaveXpath)
    private static WebElement ResumeHeadLineSaveButton;

    @FindBy(xpath = resumeDialougeBoxCloseXpath)
    private static WebElement ResumeHeadLineCloseDialouge;



    public ResumeHeadLineUpdate() {
        PageFactory.initElements(driver,this);
    }

    public static void updateResumeHeadLine() throws InterruptedException {
        clickEle(ResumeHeadLineBox);
        clickEle(ResumeHeadLineIcon);
//        clickEle(ResumeInputBox);
        ResumeInputBox.clear();
        passValue(ResumeInputBox, PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("resumeHeadLine"));
        clickEle(ResumeHeadLineSaveButton);
//        explicit(30,ResumeHeadLineCloseDialouge,"elementtobeclickable");
        explicit(20,ResumeHeadLineCloseDialouge,"elementtobeclickable");
        clickEle(ResumeHeadLineCloseDialouge);

    }
}
