//package org;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.NoSuchElementException;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.FluentWait;
//import org.openqa.selenium.support.ui.Wait;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//import java.time.Duration;
//import java.util.function.Function;
//
//public class Seleniumwaits {
//    public static void main(String[] args) {
//        WebDriver driver = new ChromeDriver();
//        //@implcit waits
//
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
//
//        //@explicit waits
//
//       WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
//        wait.until(ExpectedConditions.elementToBeSelected());
//
//        // @Fluent Waits
//        Wait<WebDriver> waiting = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(30)).pollingEvery(Duration.ofSeconds(3)).ignoring(NoSuchElementException.class);
//
//        WebElement flue = waiting.until(new Function<WebDriver, WebElement>() {
//            @Override
//            public WebElement apply(WebDriver fluereturn) {
//                return fluereturn.findElement(By.xpath(".........."));
//            }
//        });
//
//    }
//}
