package org;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class FrameExample {


        public static void main(String[] args) {


            WebDriver driver = new ChromeDriver();
            driver.get("https://www.leafground.com/frame.xhtml");

            // to click a button inside a frame
            driver.switchTo().frame(0);
            WebElement clickMeInsideFrame = driver.findElement(By.xpath("(//button[@id='Click'and@onclick='change()'])[1]"));
            clickMeInsideFrame.click();
            String clickText = driver.findElement(By.xpath("(//button[@id='Click'and@onclick='change()'])[1]")).getText();
            System.out.println("Text after click is : " + clickText);
            driver.switchTo().defaultContent();

            //to find no frames
            List<WebElement> countFrame = driver.findElements(By.tagName("iframe"));
            int Totalframe = countFrame.size();
            System.out.println("Total no of frames = " + Totalframe);


            //to click the nested loop
            driver.switchTo().frame(2);
            WebElement innerframe = driver.findElement(By.tagName("iframe"));
            driver.switchTo().frame(innerframe);
            WebElement nestedClick = driver.findElement(By.xpath("//*[@id='Click']"));
            nestedClick.click();
            String text = driver.findElement(By.xpath("//*[@id='Click']")).getText();
            System.out.println("Nested loop button text is : " + text);

        }
    }




