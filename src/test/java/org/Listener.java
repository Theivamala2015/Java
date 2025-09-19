/*
package org;

import org.BaseClass;
import org.MyListener;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import static org.BaseClass.driver;
@Listeners(MyListener.class)
public class Listener {




    @BeforeMethod
    public void launchBrowser() {
        BaseClass.driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @AfterMethod
    public void closeBrowser() {
        driver.quit();
    }


    @Test
    public void test1() {
        driver.get("https://www.google.com/");
        WebElement textbox = driver.findElement(By.xpath("//textarea[@class='gLFyf']"));
        textbox.sendKeys("Amazon");
        System.out.println("case 1 Amazon = "+Thread.currentThread().threadId());

    }

    @Test
    public void test2() {
        driver.get("https://www.google.com/");
        WebElement textbox = driver.findElement(By.xpath("//textarea[@class='gLFyf']"));
        textbox.sendKeys("FlipKart");
        System.out.println("case 2 FlipKart = "+Thread.currentThread().threadId());

    }

    @Test
    public void test3() {
        driver.get("https://www.google.com/");
        WebElement textbox = driver.findElement(By.xpath("//textarea[@class='gLFyf']"));
        textbox.sendKeys("AJio");
        System.out.println("case 3 Ajio = " +Thread.currentThread().threadId());

    }

    @Test
    public void test4() {
        driver.get("https://www.google.com/");
        WebElement textbox = driver.findElement(By.xpath("//textarea[@class='gLFyf']"));
        textbox.sendKeys("Nykra");
        System.out.println("case 4 Nykra = "+Thread.currentThread().threadId());

    }

    @Test
    public void test5() {
        driver.get("https://www.google.com/");
        WebElement textbox = driver.findElement(By.xpath("//textarea[@class='gLFyf']"));
        textbox.sendKeys("Myntra");
        System.out.println("case 5 Myntra = "+Thread.currentThread().threadId());

    }

    @Test
    public void test6() {;
        driver.get("https://www.google.com/");
        WebElement textbox = driver.findElement(By.xpath("//textarea[@class='gLFyf']"));
        textbox.sendKeys("Meesho");
        System.out.println("case 6 Meesho = "+Thread.currentThread().threadId());

    }


}
*/
