package org;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class Dropdown {

    public static void main(String[] args) throws InterruptedException {
        String[] color = {"ABC", "Abc", "Cds", "Res","Black"};
        WebDriver driver = new EdgeDriver();
        driver.get("https://demoqa.com/select-menu");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        WebElement selectvalueDD = driver.findElement(By.id("oldSelectMenu"));
        Select drop = new Select(selectvalueDD);
      /*//drop.selectByVisibleText("Yellow");
        //drop.deselectByVisibleText("Yellow");
        //System.out.println(drop.getOptions());
       drop.selectByValue("5");
       // drop.deselectByValue("5");
      drop.selectByIndex(3);
       // drop.deselectByIndex(3);
      WebElement first =  drop.getFirstSelectedOption();
      System.out.println(first.getText());*/


        List<WebElement> list = drop.getOptions();

        for (int i = 0; i < list.size(); i++) {
            String Col = list.get(i).getText();
            if (Col.equals(color.toString())) {
                System.out.println("Test case pass");
            }
            else
                System.out.println();


//                        indexOf(color.toString()));
            }

        }

    }

