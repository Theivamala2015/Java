package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class LoginPageObjects {
    //username , password , submit
    // without using findElement method we can find element by selenium pageFactory
    //using how is one method
    @FindBy(how = How.ID,using = "email")
    public static WebElement username;

    // we can give directly without using how both are correct
    @FindBy(id = "password")
    public static WebElement password;

    @FindBy(id = "submitBTN")
    public static WebElement submit;


// ----this code is modified as the above code using page factory-------//
   /* public static WebElement username(WebDriver driver){
        return driver.findElement(By.id("email"));
    }
    public static WebElement password(WebDriver driver){
        return driver.findElement(By.id("password"));
    }
    public static WebElement submit(WebDriver driver){
        return driver.findElement(By.id("submitBTN"));
    }*/
}
