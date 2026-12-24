package id.co.juaracoding.testng;

import id.co.juaracoding.util.Calculator;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class CalculatorTest {

    Calculator calculator;

    @BeforeClass
    public void setUp() {
        calculator = new Calculator();
    }

    @Test(priority = 1)
    public void testAdd() {
        int result = calculator.add(2, 3);
        Assert.assertEquals(result, 5);
    }

    @Test(priority = 2)
    public void testSubtract() {
        int result = calculator.subtract(5, 3);
        Assert.assertEquals(result, 2);
    }

    @Test(priority = 3)
    public void testMultiply() {
        int result = calculator.multiply(4, 3);
        Assert.assertEquals(result, 12);
    }

    @Test(priority = 4)
    public void testDivide() {
        double result = calculator.divide(10, 2);
        Assert.assertEquals(result, 5.0);
    }

    @Test(priority = 5, expectedExceptions = IllegalArgumentException.class)
    public void testDivideByZero() {
        calculator.divide(10, 0);
    }

}