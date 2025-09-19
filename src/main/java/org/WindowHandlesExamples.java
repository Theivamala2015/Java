package org;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class WindowHandlesExamples {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.leafground.com/");
        WebElement mouseover3 = driver.findElement(By.xpath("//li[@id='menuform:j_idt39']/a"));
        mouseover3.click();
        WebElement text = driver.findElement(By.id("menuform:m_window"));
        text.click();
        String oldWindow = driver.getWindowHandle();

        // to switch to the new window and perform functions on new window
        WebElement clickme = driver.findElement(By.id("j_idt88:new"));
        clickme.click();
        Set<String> allwindows = driver.getWindowHandles();
        for (String newwindow : allwindows) {
            driver.switchTo().window(newwindow);
        }
        WebElement dailyquiz = driver.findElement(By.id("j_idt107"));
        dailyquiz.click();
       driver.close();

        driver.switchTo().window(oldWindow);

        // to find the number of windows opened

        WebElement ismultiple = driver.findElement(By.id("j_idt88:j_idt91"));
        ismultiple.click();
        int noOfWindows = driver.getWindowHandles().size();
        System.out.println("No of windows opened = " + noOfWindows);
        Set<String> multWin = driver.getWindowHandles();
        for (String handle : multWin) {
            if (!handle.equals(oldWindow)) { // Close only if it's NOT the old window
                driver.switchTo().window(handle);
                driver.close();
            }
        }

// Switch back to the original window
        driver.switchTo().window(oldWindow);

        //to close all windows except parent window
       WebElement closeWindow = driver.findElement(By.id("j_idt88:j_idt93"));
        closeWindow.click();
        Set <String> currentAllWindow = driver.getWindowHandles();
        for (String WinHand : currentAllWindow) {
            if (!WinHand.equals(oldWindow)) {
                driver.switchTo().window(WinHand);
                driver.close();
            }
        }
        driver.switchTo().window(oldWindow);
            }

        }






