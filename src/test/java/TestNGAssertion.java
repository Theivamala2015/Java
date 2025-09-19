import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TestNGAssertion {

    // Hard Assert
    @Test(dataProvider = "calculationHard")
    public void sumOfTwoNumbersHard(int x, int y) {
        int sum = x + y;
        int expected = 50;
        System.out.println("The value of X: " + x);
        System.out.println("The value of Y: " + y);
        System.out.println("The sum of two numbers = " + sum);
        System.out.println("--------------------------------------");
        Assert.assertEquals(sum, expected, "Sum did not match the expected value so fail");
    }

    @DataProvider(name = "calculationHard")
    public Object[][] dataHard() {
        return new Object[][] {
                {10, 5},
                {20, 30},
                {30, 10},
                {50, 10},
                {10, 10}
        };
    }

    // Soft Assert
    @Test(dataProvider = "calculationSoft")
    public void sumOfTwoNumbersSoft(int x, int y) {
        SoftAssert softAssert = new SoftAssert();
        int sum = x + y;
        int expected = 50;

        System.out.println("The value of X: " + x);
        System.out.println("The value of Y: " + y);
        System.out.println("The sum of two numbers = " + sum);
        System.out.println("--------------------------------------");

        softAssert.assertEquals(sum, expected, "Sum did not match the expected value but pass");
        softAssert.assertAll();  // Collects and reports all soft assertion failures
    }

    @DataProvider(name = "calculationSoft")
    public Object[][] dataSoft() {
        return new Object[][] {
                {10, 5},
                {20, 30},
                {30, 10},
                {50, 10},
                {10, 10}
        };
    }
}
