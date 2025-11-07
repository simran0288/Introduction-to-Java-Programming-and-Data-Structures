import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class CalculatorTest {
    private Calculator calculator;

    @Before
    public void setUp() {
        calculator = new Calculator();
    }

    @After
    public void tearDown() {
        calculator = null;
    }

    @Test
    public void testAddition() {
        assertEquals(10, calculator.add(5, 5));
        assertEquals(-2, calculator.add(-1, -1));
        assertEquals(0, calculator.add(3, -3));
    }

    @Test
    public void testSubtraction() {
        assertEquals(0, calculator.subtract(5, 5));
        assertEquals(-2, calculator.subtract(-1, 1));
        assertEquals(6, calculator.subtract(3, -3));
    }

    @Test
    public void testMultiplication() {
        assertEquals(25, calculator.multiply(5, 5));
        assertEquals(1, calculator.multiply(-1, -1));
        assertEquals(-9, calculator.multiply(3, -3));
    }

    @Test
    public void testDivision() {
        assertEquals(1, calculator.divide(5, 5));
        assertEquals(3, calculator.divide(9, 3));
        assertEquals(-2, calculator.divide(6, -3));
    }

    @Test(expected = ArithmeticException.class)
    public void testDivideByZero() {
        calculator.divide(5, 0);
    }
}
