package org;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownExamples {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.leafground.com/select.xhtml");

        //Select option by index
        WebElement selecttool = driver.findElement(By.className("ui-selectonemenu"));
        Select select = new Select(selecttool);
        select.selectByIndex(2);


        //Select option by value
        WebElement selectcountry = driver.findElement(By.id("j_idt87:country_label"));
        Select sel = new Select(selectcountry);
//sel.selectByValue();

    }
}