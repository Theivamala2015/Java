package Testcases;

import PageObjects.LoginPageObjects;
import PageObjects.UpdatePageObjects;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

public class UpdateTestCase {

    @Test
    public void updates() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("http://phptravels.net/login");
        Thread.sleep(3000);


        PageFactory.initElements(driver, LoginPageObjects.class);


        LoginPageObjects.username.sendKeys("admin@phptravels.com");
        LoginPageObjects.password.sendKeys("demoadmin");
        LoginPageObjects.submit.click();
        Thread.sleep(3000);


        PageFactory.initElements(driver,UpdatePageObjects.class);
        UpdatePageObjects.myProfile.click();
        UpdatePageObjects.phoneNumber.sendKeys("123456789");
        UpdatePageObjects.city.sendKeys("Fazil");
        UpdatePageObjects.UpdateButton.click();

    }

}

