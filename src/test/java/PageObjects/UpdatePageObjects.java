package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class UpdatePageObjects {


    @FindBy(xpath = "//span[text()='My Profile']")
    public static WebElement myProfile;

    @FindBy(id = "Phone")
    public static WebElement phoneNumber;

    @FindBy(id = "City")
    public static WebElement city;

    @FindBy(xpath = "//*[@type='submit']")
    public static WebElement UpdateButton;


}
