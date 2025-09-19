package org;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class LinkInteraction {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.leafground.com/");
        WebElement elementbutton = driver.findElement(By.xpath("//ul[@id='menuform:j_idt37']/li[3]/a"));
        elementbutton.click();
        WebElement buttonlink = driver.findElement(By.xpath("//*[@class='rotated-icon']"));
        buttonlink.click();

        //Finding the given button is Enable or Disable
        WebElement disabled = driver.findElement(By.xpath("//form[@id='j_idt88']/div/div/div[2]"));
        boolean confirm = disabled.isEnabled();
        System.out.println(confirm);

        //Finding button position by xy
        WebElement findposition = driver.findElement(By.xpath("//*[@id='j_idt88:j_idt94']"));
        Point xyposition = findposition.getLocation();
        int xvalue = xyposition.getX();
        int yvalue = xyposition.getY();
        System.out.println("Value of X is = "+xvalue);
        System.out.println("Value of Y is = "+yvalue);

        //Finding the color of the button
        WebElement findcolour = driver.findElement(By.id("j_idt88:j_idt96"));
        String colour = findcolour.getCssValue(    "background");
        System.out.println("The colour of the button is = "+colour);

        //Finding the size of the button
        WebElement sizebutton = driver.findElement(By.id("j_idt88:j_idt98"));
        int buttonheight = sizebutton.getSize().height;
        int buttonwidth = sizebutton.getSize().width;
        System.out.println("The height of the button is = "+buttonheight);
        System.out.println("The width of the button is = "+buttonwidth);

        //Conform if the color changed while mouse over
        WebElement changecolour = driver.findElement(By.id("j_idt88:j_idt100"));

        //to find the colour before mouse hover
        String beforehover = changecolour.getCssValue("background-color");
        System.out.println("Colour Before Mouse Hover ="+beforehover);

        //to find the colour after mouse hover
        Actions actions = new Actions(driver);
        actions.moveToElement(changecolour).perform();


        String afterhover = changecolour.getCssValue("background-color");
        System.out.println("Colour After Mouse Hover ="+afterhover);




    }
}
