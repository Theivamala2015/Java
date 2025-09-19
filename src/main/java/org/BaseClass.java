package org;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import static java.awt.SystemColor.text;

public class BaseClass {
    public static WebDriver driver;

    // Reusable method to launch browser
    public WebDriver launchBrowser(String browserName, String url) {
        switch (browserName.toLowerCase()) {
            case "chrome":
                driver = new ChromeDriver();
                break;
            case "firefox":
                driver = new FirefoxDriver();
                break;
            case "edge":
                driver = new EdgeDriver();
                break;
            default:
                System.out.println("Invalid browser name. Launching Chrome by default.");
                driver = new ChromeDriver();
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(url);

        return driver;
    }
    //@ TakesScreenShor method
    public void takeScreenshot(String pagename) {
        // Typecast to TakesScreenshot
        TakesScreenshot ts = (TakesScreenshot) driver;

        // Take screenshot and store it in a temporary file
        File src = ts.getScreenshotAs(OutputType.FILE);

        // Generate timestamp
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
// File Location
        String Location = "C:\\Users\\Muthumani\\Desktop\\Selenium screenshort\\files";
        // Create destination file
        File dest = new File(Location + pagename + "_" + timestamp + ".png");

        // Copy screenshot to destination
        try {
            FileUtils.copyFile(src, dest);
            System.out.println("Screenshot saved to: " + dest.getAbsolutePath());
        } catch (IOException e) {
            System.out.println("Failed to save screenshot: " + e.getMessage());
        }}

    public static void sentText(By locator, String text) {
        WebElement element = driver.findElement(locator);
        element.clear();
        element.sendKeys(text);


    }

}




