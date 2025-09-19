package org;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class DropDownIteration {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://demoqa.com/select-menu");
        driver.manage().window().maximize();
        WebElement colour = driver.findElement(By.xpath("//*[@id='oldSelectMenu']"));
        Select paint = new Select(colour);
        List<WebElement> array = paint.getOptions();
        for (int i = 0; i < array.size(); i++) {
            String iterate = array.get(i).getText().trim();

        }


    }



}