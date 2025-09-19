package org;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragDropExample {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.leafground.com/drag.xhtml");
        driver.manage().window().maximize();

        //to drag and drop
        WebElement drag = driver.findElement(By.xpath("//div[@id='form:drag']"));
        WebElement drop = driver.findElement(By.xpath("//div[@id='form:drop_header']"));
        Actions actions = new Actions(driver);
        //one method to drag and drop
        // actions.clickAndHold(drag).moveToElement(drop).release().build().perform();
        //another method
        actions.dragAndDrop(drag, drop).build().perform();
    }
}