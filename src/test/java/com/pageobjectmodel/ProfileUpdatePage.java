package com.pageobjectmodel;

import com.baseclass.BaseClass;
import com.interfaceelement.profileUpdateElement;
import com.pageobjectmanager.PageObjectManager;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.time.Duration;

public class ProfileUpdatePage extends BaseClass implements profileUpdateElement {

    @FindBy(partialLinkText =profilePartialLinkText )
    private static WebElement profileComplete;

    @FindBy(xpath = updateIconXpath)
    private static WebElement update;

    @FindBy(id = nameId)
    private static WebElement updateName;

    @FindBy(xpath = saveBtnXpath)
    private static WebElement save;

    @FindBy(id = locationxpatID)
    private static WebElement location;

    @FindBy(id=TownNameID)
    private static WebElement town;

    @FindBy(xpath = closeXpath)
    private static WebElement close;

    public ProfileUpdatePage() {
        PageFactory.initElements(driver,this);
    }
    public static void updateProfile() throws AWTException, InterruptedException {
        clickEle(profileComplete);
        clickEle(update);
        clickEle(updateName);
        updateName.clear();
        passValue(updateName, PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("userName"));
//        location.clear();
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
//        passValue(location, PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("location"));
//        wait.until(ExpectedConditions.visibilityOf(town));
//        passValue(town, PageObjectManager.getPageObjectManager().getFileReaderManager().getProperty("town"));
//        clickEle(save);

        explicit(30,close,"elementtobevisible");

        clickEle(close);


    }
}
