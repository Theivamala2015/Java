package PageFactoryWithoutAnnotations;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

public class LoginWithoutFindBy {

    // This method is not using in projects only for interview perspective

    // Because rather than give a  id or name in elements compiler search id or name its time taking so explicitly giving is better

    // why are using static keyword means page factory is static method
    // so we cannot use static method in nonstatic method

    // Username is identified by name which is present in inspect
    public static WebElement username;
    public static WebElement password;
    public static WebElement submit;


@Test
    public void Login() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        Thread.sleep(5000);


    PageFactory.initElements(driver, LoginWithoutFindBy.class);
        username.sendKeys("Admin");
        password.sendKeys("admin123");
        submit.click();



    }

}
