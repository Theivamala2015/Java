package org;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class TableExample {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.leafground.com/table.xhtml");

        //to find no of columns in table tag name of columns is "th"
       List<WebElement> columnSize =  driver.findElements(By.tagName("th"));
       int noofColumn = columnSize.size();
        System.out.println("Total no of columns in the table is "+noofColumn);

        //to find no of rows in table tag name of columns is "tr"
        List<WebElement> rowSize =  driver.findElements(By.tagName("tr"));
        int noofrows = rowSize.size();
        System.out.println("Total no of rows in the table is "+noofrows);
    }
}
