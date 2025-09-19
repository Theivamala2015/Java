package org;


import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertHandling {

    public static void main(String[] args) throws InterruptedException {
//        WebDriver driver = new ChromeDriver();
//        driver.get("https://demoqa.com/alerts");
//        driver.manage().window().maximize();
//        JavascriptExecutor js = (JavascriptExecutor) driver;
//        js.executeScript("document.getElementById('alertButton').click();");
////        driver.findElement(By.id("alertButton")).click();
//        Thread.sleep(10000);
//        Alert al =driver.switchTo().alert();
//        al.accept();
//driver.quit();
//            }

WebDriver driver = new ChromeDriver();
driver.get("https://www.selenium.dev/selenium/web/alerts.html#");
driver.manage().window().maximize();
WebElement testofaconfirm = driver.findElement(By.id("confirm"));
testofaconfirm.click();
Alert alt = driver.switchTo().alert();
alt.accept();
String hed = driver.findElement(By.xpath("//*[text()='Heading']")).getText();
        System.out.println(hed);
    }

        }

