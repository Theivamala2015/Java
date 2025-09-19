package org;


import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


public class HelloTestNGTest {

    @Test
    public void helloTest() {
        System.out.println("Method 1");
        System.out.println("Hello from TestNG");
        System.out.println(" ");

    }

    @Parameters({"school", "place"})
    @Test
    public void result(String school, String place) {
        System.out.println("Method 2");
        System.out.println(school + " School " + place);
        System.out.println("===================================================================");

    }

    @Test(dataProvider = "Score")
    public void result1(String name, int result) {
        System.out.println("Method 3");
        System.out.println(name + " got " + result + " place ");
        System.out.println("**********************************************************");

    }

    @DataProvider(name = "Score")
    public Object[][] data1() {
        return new Object[][]{
                {"Dhruv", 1},
                {"Adhav", 2},
                {"Isha", 3},
                {"Koushith", 4},
                {"Avinesh", 5}
        };
    }

    @Test(dataProvider = "Calculation")
    public void sumOfTwoNumbers(int x, int y) {

        int sum = x + y;

        System.out.println("Method 4");
        System.out.println("The value of X: " + x);
        System.out.println("The value of Y: " + y);
        System.out.println("The sum of two numbers = " + sum);
        System.out.println("--------------------------------------");

    }

    @DataProvider(name = "Calculation")
    public Object[][] data() {
        return new Object[][]{
                {10, 5},
                {20, 30},
                {30, 10},
                {50, 10},
                {10, 10}
        };
    }
}
