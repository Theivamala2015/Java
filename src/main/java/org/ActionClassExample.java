package org;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionClassExample {
    public static void main(String[] args) {
WebDriver driver = new ChromeDriver();
driver.get("https://jqueryui.com/droppable/");

//Action class drag and Drop methods
        driver.switchTo().frame(0);
        WebElement Dragfile = driver.findElement(By.id("draggable"));
        WebElement dropfile = driver.findElement(By.id("droppable"));
        Actions act = new Actions(driver);
        act.dragAndDrop(Dragfile,dropfile).perform();


    }
    }


