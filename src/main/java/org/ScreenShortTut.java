package org;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class ScreenShortTut {
    static BaseClass base = new BaseClass();

    public static void main(String[] args) throws IOException, AWTException {

        WebDriver driver = base.launchBrowser("chrome", "https://www.google.com");

        // Take screenshot
        TakesScreenshot screenshot = (TakesScreenshot) driver;

        File srcFile = screenshot.getScreenshotAs(OutputType.FILE);

        // Provide full path with filename and extension
        File destFile = new File("C:\\Users\\Muthumani\\Desktop\\Selenium screenshort\\files.png");

        // Copy file to destination
        //FileUtils.copyFile(srcFile, destFile);
        // or we can use
        FileHandler.copy(srcFile,destFile);

        // Optional: Close browser
        driver.quit();

        driver.get("https://www.amazon.in/deals?ref_=nav_cs_gb");

        Robot robo = new Robot();
        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        Rectangle size  = new Rectangle(screen);
        BufferedImage source = robo.createScreenCapture(size);
        File destination = new File("C:\\Users\\Muthumani\\Desktop\\screenshotpic\\files.png");
        ImageIO.write(source,"png",destination);


    }
}
