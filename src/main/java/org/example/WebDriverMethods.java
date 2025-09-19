package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import javax.lang.model.element.Element;

import static javax.lang.model.element.Element.*;

public class WebDriverMethods {

        public void findEMethod() {
            WebDriverManager.chromedriver().setup();
            WebDriver driver = new ChromeDriver();
            driver.get("https://www.flipkart.com/");
            driver.findElement(By.xpath("//div[@class='H6-NpN _3N4_BX']")).click();
            driver.findElement(By.xpath("//input[@class=\"r4vIwl BV+Dqf\"]")).sendKeys("deivamala@gmail.com");
            driver.findElement(By.xpath("//button[@class=\"QqFHMw twnTnD _7Pd1Fp\"]")).click();
            driver.close();
        }

        public void getmethods(){
            WebDriverManager.chromedriver().setup();
            WebDriver driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.get("https://www.flipkart.com/");
           // WebElement element = driver.findElement(By.xpath("//div[@class=\"_1wE2Px\"])).click();
            //WebElement element = driver.findElement(By.xpath(WebElement element = driver.findElement(By.xpath("//*[@class=\"_1BJVlg _11MZbx\"]"));)).click;
          //  String Att = element.getAttribute("class");
          //  System.out.println(Att);

           /* String a = element.getText();
            String title = driver.getTitle();
            System.out.println(a);
           // driver.close();
            System.out.println(title);
            String currentUrl = driver.getCurrentUrl();
            driver.navigate().to("https://www.amazon.com");
            driver.findElement(By.xpath("//*[text()='Amazon.in']")).click();
            driver.navigate().back();
            driver.navigate().forward();
*/

        }
    public static void main(String[] args) {
        WebDriverMethods meth = new WebDriverMethods();
        //meth.findEMethod();
        meth.getmethods();
        }
    }