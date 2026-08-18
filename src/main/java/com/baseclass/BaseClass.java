package com.baseclass;


import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentReporter;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.listener.ExtentReport_Test;
import org.junit.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.Rectangle;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;

public class BaseClass {

    public static WebDriver driver;
    public static WebElement element;
    public static ExtentReports extentReports;
    public static  File file;

    public static void browserLaunch(String BrowserName) {

        try {
            if (BrowserName.equalsIgnoreCase("chrome")) {
                driver = new ChromeDriver();
            } else if (BrowserName.equalsIgnoreCase("edge")) {
                driver = new EdgeDriver();
            } else if (BrowserName.equalsIgnoreCase("firefox")) {
                driver = new FirefoxDriver();
            } else if (BrowserName.equalsIgnoreCase("safari")) {
                driver = new SafariDriver();
            }
        } catch (Exception e) {
            Assert.fail("ERROR OCCURRED DURING BROWSER OPENING"+e.getMessage());
        }
        driver.manage().window().maximize();
    }

    protected static void close(String name) {
        try {
            if (name.equalsIgnoreCase("quit")) {
                driver.quit();
            } else if (name.equalsIgnoreCase("close")) {
                driver.close();
            }
        } catch (Exception e) {
            Assert.fail("ERROR OCCURRED DURING BROWSER CLOSE");
        }
    }

    protected static void navigateTo(String Url) {
        try {
            driver.navigate().to(Url);
        } catch (Exception e) {
            Assert.fail("ERROR OCCURRED DURING BROWSER NAVIGATE");
        }
    }

    protected static void openUrl(String Url) {
        try {
            driver.get(Url);
        } catch (Exception e) {
            Assert.fail("ERROR OCCURRED DURING BROWSER OPENING"+e.getMessage());
        }
    }

    protected static void navigates(String nav) {
        try {
            switch (nav.toLowerCase()) {
                case "forward":
                    driver.navigate().forward();
                    break;
                case "back":
                    driver.navigate().back();
                    break;
                case "refresh":
                    driver.navigate().refresh();
                    break;
                default:
                    System.out.println("Method not available");
            }
        } catch (Exception e) {
            Assert.fail("ERROR OCCURRED DURING NAVIGATION");
        }
    }

    public static void simpleAlert(int a) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(a));
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());

            System.out.println(alert.getText()); // Print alert message
            alert.accept();

        } catch (Exception e) {
            Assert.fail("ERROR OCCURRED DURING ALERT ACCEPT " + e);
        }
    }

    protected static void confirmAlertAccept() {
        try {
            driver.switchTo().alert().accept();

        } catch (Exception e) {
            Assert.fail("ERROR OCCURRED DURING ALERT ACCEPT"+e);
        }
    }

    protected static void confirmAlertCancel() {
        try {
            driver.switchTo().alert().dismiss();
        } catch (Exception e) {
            Assert.fail("ERROR OCCURRED DURING ALERT CANCEL");
        }
    }

    protected static void promptAlert(String value) {
        try {
            driver.switchTo().alert().sendKeys(value);
            driver.switchTo().alert().accept();
        } catch (Exception e) {
            Assert.fail("ERROR OCCURRED DURING ALERT PROMPT ALERT");
        }
    }

    public static void clickEle(WebElement element) {
        try {
            element.click();
        } catch (Exception e) {
            Assert.fail("ERROR OCCURRED DURING CLICK ELEMENT"+e);
        }
    }

    public static WebElement findElement(String Xpath) {
        try {
            WebElement element1 = driver.findElement(By.xpath(Xpath));
            return element1;
        } catch (Exception u) {
            Assert.fail("ERROR OCCURRED DURING FINDING ELEMENT");
        }return null;
    }
    public static void allActions(String actions) {
        Actions a = new Actions(driver);
        try {
            switch (actions.toLowerCase()) {
                case "click":
                    a.click(element).perform();
                    break;
                case "doubleclick":
                    a.doubleClick(element).build().perform();
                    break;
                case "rightclick":
                    a.contextClick(element).perform();
                    break;
                case "movetoelement":
                    a.moveToElement(element).perform();
                    break;
                default:
            }
        } catch (Exception e) {
            Assert.fail("ERROR OCCURRED DURING CLICK ELEMENT");
        }
    }

    //    protected static void frame(int f){
//        try{
//            driver.switchTo().frame(f);
//        } catch (Exception e) {
//            Assert.fail("ERROR OCCURRED DURING FRAME");
//        }
//    }
    protected static void switch_frame(WebElement ele_ment) {
        try {
            driver.switchTo().frame(ele_ment);
        } catch (Exception e) {
            Assert.fail("ERROR OCCURRED DURING SWITCHING FRAME");
        }
    }

    protected static void passValue(WebElement ele_ment,String value) {
        try {
            ele_ment.sendKeys(value);
        } catch (Exception e) {
            Assert.fail("ERROR OCCURRED DURING PASSING VALUE"+e);
        }
    }

    protected static void robo(String action) {
        try {
            Robot r = new Robot();
            switch (action.toLowerCase()) {
                case "enter":
                    r.keyPress(KeyEvent.VK_ENTER);
                    break;
                case "up":
                    r.keyPress(KeyEvent.VK_UP);
                    break;
                case "down":
                    r.keyPress(KeyEvent.VK_DOWN);
                    break;
            }
        } catch (Exception e) {
            Assert.fail("ERROR OCCURRED DURING ROBOT ACTIONS" + e);
        }
    }

    protected static void windowHandles(int id) {
        try {
            Set<String> windowHandles = driver.getWindowHandles();
            List<String> allWindows = new ArrayList<>(windowHandles);
            driver.switchTo().window(allWindows.get(id));
        } catch (Exception e) {
            Assert.fail("ERROR OCCURRED DURING WINDOW HANDLES");
        }
    }

    protected static void dropDownSelect(String type, String valueName) {
        Select s = new Select(element);
        try {
            if (s.isMultiple()) {
                if (type.equalsIgnoreCase("value"))
                    s.selectByValue(valueName);
                else if (type.equalsIgnoreCase("index")) {
                    s.selectByIndex(Integer.parseInt(valueName));
                } else if (type.equalsIgnoreCase("visibletext")) {
                    s.selectByVisibleText(valueName);
                }
            }
        } catch (Exception e) {
            Assert.fail("ERROR OCCURRED DURING SELECTING OPTIONS ");
        }
    }

    protected static void dropDownDeselect(String type, String valueName) {
        Select s = new Select(element);
        try {
            if (s.isMultiple()) {
                if (type.equalsIgnoreCase("value"))
                    s.deselectByValue(valueName);
                else if (type.equalsIgnoreCase("value")) {
                    s.deselectByIndex(Integer.parseInt(valueName));
                } else if (type.equalsIgnoreCase("visibletext)")) {
                    s.deselectByVisibleText(valueName);
                }
            }
        } catch (Exception e) {
            Assert.fail("ERROR OCCURRED DURING SELECTING OPTIONS ");
        }
    }

    protected static void checkBox(String action) {
        try {
            if (action.equalsIgnoreCase("check")) {
                if (element.isSelected() == false) {
                    element.click();
                } else {
                    System.out.println("Element is already checked");
                }
            } else if (action.equalsIgnoreCase("uncheck")) {
                if (element.isSelected() == true) {
                    element.click();
                } else {
                    System.out.println("Element is already unchecked");
                }
            }
        } catch (Exception e) {
            Assert.fail("ERROR OCCURRED DURING checkbox Selection");
        }
    }

    protected static void getAllOptions() {
        Select s = new Select(element);
        try {
            List<WebElement> options = s.getOptions();
            for (WebElement op : options) {
                System.out.println(op.getText());
            }
        } catch (Exception e) {
            Assert.fail("ERROR OCCURRED DURING GET ALL OPTIONS ");
        }
    }

    protected static void getTitle() {
        try {
            System.out.println(driver.getTitle());
        } catch (Exception e) {
            Assert.fail("ERROR OCCURRED DURING GETTING TITLE ");
        }
    }

    protected static void getCurrentUrl() {
        try {
            System.out.println(driver.getCurrentUrl());
        } catch (Exception e) {
            Assert.fail("ERROR OCCURRED DURING GETTING URL ");
        }
    }

    protected static void getText(WebElement element) {
        try {
            System.out.println(element.getText());
        } catch (Exception e) {
            Assert.fail("ERROR OCCURRED DURING GETTING TEXT "+e);
        }
    }

    public static void implicitWait(int val) {
        try {
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(val));
        } catch (Exception e) {
            Assert.fail("ERROR OCCURRED DURING IMPLICIT WAIT" + e);
        }
    }

    protected static void explicit(int val, WebElement element1, String actions) {

        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(val));
            switch (actions.toLowerCase()) {

                case "elementtobeclickable":
                    wait.until(ExpectedConditions.elementToBeClickable(element1));
                    break;

                case "elementtobevisible":
                    wait.until(ExpectedConditions.visibilityOf(element1));
                    break;

                default:
                    Assert.fail("Invalid wait condition: " + actions);
            }

        } catch (Exception e) {
            Assert.fail("ERROR OCCURRED DURING EXPLICIT WAIT : " + e.getMessage());
        }
    }

    protected static void entireScreenShot() throws AWTException, IOException {
        Robot ro = new Robot();
        Rectangle r = new Rectangle(Toolkit.getDefaultToolkit().getScreenSize());
        BufferedImage image = ro.createScreenCapture(r);
        Date date = new Date();
        String fileFormat = date.toString().replace(' ', '_').replace(':', '_');
        File file = new File("C:\\Users\\gokul\\IdeaProjects\\Maven_Project\\screenshot\\"+fileFormat+".png");
        try {
            ImageIO.write(image, "png", file);
        } catch (Exception e) {
            Assert.fail("ERROR OCCURRED DURING SCREEN SHOT" + e.getMessage());
        }
    }

    protected static void jsExecutor(String name) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        try {
            switch (name.toLowerCase()) {
                case "scrollup":
                    js.executeScript("window.scrollBy(0,-1000)");
                    break;
                case "scrolldown":
                    js.executeScript("window.scrollBy(0,2000)");
                    break;
                case "scrollintoview":
                    js.executeScript("arguments[0].scrollIntoView();", element);
                    break;
                case "click":
                    js.executeScript("arguments[0].click();", element);
                    break;
            }
        } catch (Exception e) {
            Assert.fail("ERROR OCCURRED DURING JAVA SCRIPTE EXECUTOR" + e.getMessage());
        }
    }

    protected static void jsExecutorValuePass(String value) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        try {
            js.executeScript("arguments[0].value=arguments[1];", element, value);
        } catch (Exception e) {
            Assert.fail("ERROR OCCURRED DURING JAVA SCRIPTE EXECUTOR" + e.getMessage());
        }
    }
    protected static void getFirstSelectOption() {
        Select sl = new Select(element);
        try {
            WebElement firstSelectedOption = sl.getFirstSelectedOption();
            System.out.println(firstSelectedOption.getText());
        } catch (Exception e) {
            Assert.fail("ERROR OCCURRED DURING GETTING FIRST SELECT OPTION" + e.getMessage());
        }
    }
    protected static void getAllSelectOption() {
        Select sl = new Select(element);
        try {
            List<WebElement> allSelectedOptions = sl.getAllSelectedOptions();
            for (WebElement all:allSelectedOptions){
                System.out.println(all.getText());
            }
        } catch (Exception e) {
            Assert.fail("ERROR OCCURRED DURING GETTING All SELECTED OPTIONS" + e.getMessage());
        }
    }
    protected static void radioButton() {
        try {
            if (element.isSelected() == false) {
                element.click();
            } else {
                System.out.println("Radio button is already selected");
            }
        } catch (Exception e) {
            Assert.fail("ERROR OCCURRED DURING RADIO BUTTON SELECTION");
        }
    }
    protected static void dragAndDrop(WebElement source,WebElement target){
        Actions act = new Actions(driver);
        try{
            act.dragAndDrop(source,target).perform();
        } catch (Exception e) {
            Assert.fail("ERROR OCCURRED DURING DRAG AND DROP");
        }
    }

    protected static void validation(String name,WebElement element){
        try{
            Assert.assertEquals(name,element);
        }
        catch (Exception e ){
            Assert.fail("ERROR OCCURED DURING VALIDATION"+e.getMessage());
        }
    }

    protected static void fileUpload(String filePath){
        try{
            Robot robot = new Robot();
            StringSelection fileUpload = new StringSelection(filePath);
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(fileUpload,null);

            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyPress(KeyEvent.VK_ENTER);

        } catch (Exception e) {
            Assert.fail("ERROR OCCURED DURING FILE UPLOAD");
        }
    }

//    public static void extendReportStart(String Location){
//
//        extentReports = new ExtentReports();
//        file = new File(Location);
//        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(file);
//        extentReports.attachReporter(sparkReporter);
//        extentReports.setSystemInfo("OS",System.getProperty("os.name"));
//        extentReports.setSystemInfo("Java Version",System.getProperty("java.version"));
//        ExtentReport_Test.extentTest =
//                extentReports.createTest("Naukri Automation Test");
//
//    }
    public static void extendReportStart(String Location){

        extentReports = new ExtentReports();
        file = new File(Location);
        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(file);
        extentReports.attachReporter(sparkReporter);
        extentReports.setSystemInfo("OS", System.getProperty("os.name"));
        extentReports.setSystemInfo("Java Version",System.getProperty("java.version"));
    }
    protected static void extentReportTearDown(String Location) throws IOException {
        extentReports.flush();
        file = new File(Location);
        Desktop.getDesktop().browse((file).toURI());
    }

    public static String takeScreenShot() throws IOException {
        TakesScreenshot screenshot =(TakesScreenshot) driver;
        String timeStamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
        File scrFile = screenshot.getScreenshotAs(OutputType.FILE);
        //File fileOne = new File("C:\\Users\\gokul\\IdeaProjects\\Nakuri_Project\\ScreenShots\\screenshot_"+timeStamp+".png");
        File destFile = new File("ScreenShot.png"+"_"+timeStamp+".png");
        FileHandler.copy(scrFile,destFile);
        return destFile.getAbsolutePath();
    }
}
