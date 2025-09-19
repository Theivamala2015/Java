package org;

import org.checkerframework.checker.units.qual.s;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class LinkExample {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        /*//driver.get("https://www.leafground.com/link.xhtml"); .get will not use .navigate have to be used becoz
        in .get we cannot refresh ,forward or backward so we use navigate*/
        driver.navigate().to("https://www.leafground.com/link.xhtml");
        WebElement link1 = driver.findElement(By.linkText("Go to Dashboard"));
        link1.click();

        driver.navigate().back();

        //to find destination without clicking
        WebElement wheretogo = driver.findElement(By.partialLinkText("Find the URL"));
       String Where = wheretogo.getAttribute("href");
        System.out.println("The Destinated URL after clicking link is "+Where);

        //to find the link is broken
        WebElement isItBroken = driver.findElement(By.linkText("Broken?"));
        isItBroken.click();

        String titleofTab = driver.getTitle();

        if (titleofTab.contains("404")) {
            System.out.println("The link is broken");
        }

        driver.navigate().back();

       /* //to interact with duplicate link  using the old ref name
        link1.click(); if we the old ref name eventhough its same we will get staleElementException
                it means we already backward that page and it automatically refreshed so we should
        find the same Element againby copyingthe same Xpath this will commonly*/

        WebElement link2 = driver.findElement(By.linkText("Go to Dashboard"));
        link2.click();

        driver.navigate().back();

        //to find how many links in the page

       List<WebElement> totalLinks = driver.findElements(By.tagName("a"));
       int Count = totalLinks.size();
        System.out.println("Total no of Links is "+Count);

        driver.navigate().back();




    }
}
