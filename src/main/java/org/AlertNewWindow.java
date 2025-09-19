package org;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.util.Set;

public class AlertNewWindow {
    public static void main(String[] args) {


        WebDriver driver = new ChromeDriver();
        driver.get("https://www.selenium.dev/selenium/web/alerts.html#");
        driver.manage().window().maximize();
        WebElement seclink = driver.findElement(By.xpath("//*[@id='open-window-with-onload-alert']"));
        seclink.click();
        String parentWindow = driver.getWindowHandle();
        Set<String> allWins = driver.getWindowHandles();
        for (String iterate : allWins) {
            if (iterate.equals(parentWindow)) {
                continue;
            } else {
                driver.switchTo().window(iterate);
                break;
            }
        }


        Alert next = driver.switchTo().alert();
        next.accept();
        String tex = driver.findElement(By.xpath("//*[text()='Page with onload event handler']")).getText();
        System.out.println(tex);
        Actions actions = new Actions(driver);


    }

    }
