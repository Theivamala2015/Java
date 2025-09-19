package Testcases;

import PageObjects.LoginPageObjects;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

public class LoginTestCase {

    @Test
    public void login() throws InterruptedException{
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("http://phptravels.net/login");
        Thread.sleep(3000);

        PageFactory.initElements(driver,LoginPageObjects.class);

        LoginPageObjects.username.sendKeys("admin@phptravels.com");
        LoginPageObjects.password.sendKeys("demoadmin");
        LoginPageObjects.submit.click();



        //-------This code is modified as the above using page factory------//
        /*LoginPageObjects.username(driver).sendKeys("admin@phptravels.com");
        LoginPageObjects.password(driver).sendKeys("demoadmin");
        LoginPageObjects.submit(driver).click();
*/

//This codes are changing to the above way
       /* WebElement userName = driver.findElement(By.id("email"));
        userName.sendKeys("admin@phptravels.com");

        WebElement password = driver.findElement(By.id("password"));
        password.sendKeys("demoadmin");

        WebElement submit = driver.findElement(By.id("submitBTN"));
        submit.click();
        driver.quit();*/
    }
}
