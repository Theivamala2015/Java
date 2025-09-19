/*
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import static org.BaseClass.driver;

public class ParallelDriversTest {

    @BeforeMethod
            public static void launchBrower(){
        WebDriver driver = new ChromeDriver();
    }
    @AfterMethod
    public static void CloseBrowser(){
        driver.quit();
    }

    @Test
    public void test1() {
        driver.get("https://www.google.com/");
        WebElement textbox = driver.findElement(By.xpath("//textarea[@class='gLFyf']"));
        textbox.sendKeys("Amazon");
        System.out.println("case 1 Amazon = "+Thread.currentThread().threadId());
        //driver.quit();
    }

    @Test
    public void test2() {
        driver.get("https://www.google.com/");
        WebElement textbox = driver.findElement(By.xpath("//textarea[@class='gLFyf']"));
        textbox.sendKeys("FlipKart");
        System.out.println("case 2 FlipKart = "+Thread.currentThread().threadId());
        driver.quit();
    }

    @Test
    public void test3() {
        driver.get("https://www.google.com/");
        WebElement textbox = driver.findElement(By.xpath("//textarea[@class='gLFyf']"));
        textbox.sendKeys("AJio");
        System.out.println("case 3 Ajio = " +Thread.currentThread().threadId());
        driver.quit();
    }

    @Test
    public void test4() {
        driver.get("https://www.google.com/");
        WebElement textbox = driver.findElement(By.xpath("//textarea[@class='gLFyf']"));
        textbox.sendKeys("Nykra");
        System.out.println("case 4 Nykra = "+Thread.currentThread().threadId());
        driver.quit();
    }

    @Test
    public void test5() {
        driver.get("https://www.google.com/");
        WebElement textbox = driver.findElement(By.xpath("//textarea[@class='gLFyf']"));
        textbox.sendKeys("Myntra");
        System.out.println("case 5 Myntra = "+Thread.currentThread().threadId());
        driver.quit();
    }

    @Test
    public void test6() {;
        driver.get("https://www.google.com/");
        WebElement textbox = driver.findElement(By.xpath("//textarea[@class='gLFyf']"));
        textbox.sendKeys("Meesho");
        System.out.println("case 6 Meesho = "+Thread.currentThread().threadId());
        driver.quit();
    }

    @Test
    public void test7() {
        driver.get("https://www.google.com/");
        WebElement textbox = driver.findElement(By.xpath("//textarea[@class='gLFyf']"));
        textbox.sendKeys("Shopsy");
        System.out.println("case 7 Shopsy = "+Thread.currentThread().threadId());
        driver.quit();
    }

    @Test
    public void test8() {
        driver.get("https://www.google.com/");
        WebElement textbox = driver.findElement(By.xpath("//textarea[@class='gLFyf']"));
        textbox.sendKeys("Pantaloons");
        System.out.println("case 8 Pantaloons = "+Thread.currentThread().threadId());
        driver.quit();
    }
    @Test
    public void test9() {
        driver.get("https://www.google.com/");
        WebElement textbox = driver.findElement(By.xpath("//textarea[@class='gLFyf']"));
        textbox.sendKeys("Max");
        System.out.println("case 9 Max = "+Thread.currentThread().threadId());
        driver.quit();
}
    @Test
    public void test10() {
        driver.get("https://www.google.com/");
        WebElement textbox = driver.findElement(By.xpath("//textarea[@class='gLFyf']"));
        textbox.sendKeys("Nike");
        System.out.println("case 10 Nike = " + Thread.currentThread().threadId());
    }



}*/
