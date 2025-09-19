package org;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;
import java.util.Set;

public class FlipkartKids {
    public void getmethods() throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.flipkart.com/");
        driver.findElement(By.xpath("//div[@aria-label=\"Fashion\"]")).click();
        driver.findElement(By.xpath("//*[text()='Kids']")).click();
        driver.findElement(By.xpath("//a[@title=\"Topwear\"]")).click();
        Thread.sleep(10000);
        System.out.println(driver.findElement(By.xpath("//*[text()=\"ALANTA\"]//following-sibling::a//div//div[1]")).getText());
        driver.findElement(By.xpath("//*[text()=\"ALANTA\"]//following-sibling::a//div//div[1]")).click();
String pWin = driver.getWindowHandle();
 Set<String> allWins= driver.getWindowHandles();
 for(String eachWin: allWins){
     if (eachWin.equals(pWin)) continue;
     driver.switchTo().window(eachWin);
     driver.findElement(By.xpath("//*[text()='12 - 13 Years']//parent::li")).click();


 }


    }

    public static void main(String []args) throws InterruptedException {
        FlipkartKids kids = new  FlipkartKids();
        kids.getmethods();
    }
}