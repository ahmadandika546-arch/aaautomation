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
    public void add_returns_correct_sum() {
        int result = calculator.add(2, 3);
        Assert.assertEquals(result, 5, "2 + 3 seharusnya 5");
    }

    @Test(priority = 2)
    public void subtract_returns_correct_difference() {
        int result = calculator.subtract(5, 3);
        Assert.assertEquals(result, 2, "5 - 3 seharusnya 2");
    }

    @Test(priority = 3)
    public void multiply_returns_correct_product() {
        int result = calculator.multiply(4, 3);
        Assert.assertEquals(result, 12, "4 * 3 seharusnya 12");
    }

    @Test(priority = 4)
    public void divide_returns_correct_quotient() {
        double result = calculator.divide(10, 2);
        Assert.assertEquals(result, 5.0, 0.001, "10 / 2 seharusnya 5.0");
    }

    // TEST GAGAL / NEGATIF: Menguji pembagian dengan nol agar melempar
    // IllegalArgumentException
    @Test(priority = 5, expectedExceptions = IllegalArgumentException.class)
    public void divide_by_zero_throws_illegal_argument_exception() {
        calculator.divide(10, 0);
    }
}