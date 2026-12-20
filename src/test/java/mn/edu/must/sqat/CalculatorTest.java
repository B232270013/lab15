package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    @DisplayName("add: эерэг тоонууд")
    void addPositive() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    @DisplayName("add: сөрөг тоо")
    void addNegative() {
        assertEquals(-1, calc.add(2, -3));
    }

    @Test
    @DisplayName("subtract: энгийн тохиолдол")
    void subtractBasic() {
        assertEquals(4, calc.subtract(7, 3));
    }

    @Test
    @DisplayName("subtract: үр дүн сөрөг")
    void subtractNegativeResult() {
        assertEquals(-4, calc.subtract(3, 7));
    }

    @Test
    void multiplyPositive() {
        assertEquals(12, calc.multiply(3, 4));
    }

    @Test
    void multiplyZero() {
        assertEquals(0, calc.multiply(0, Integer.MAX_VALUE));
        assertEquals(0, calc.multiply(Integer.MIN_VALUE, 0));
    }

    @Test
    void multiplyNegative() {
        assertEquals(-12, calc.multiply(-3, 4));
        assertEquals(12, calc.multiply(-3, -4));
    }

    @Test
    void multiplyPreservesJavaOverflow() {
        assertEquals(-2, calc.multiply(Integer.MAX_VALUE, 2));
        assertEquals(Integer.MIN_VALUE, calc.multiply(Integer.MIN_VALUE, -1));
    }

    @Test
    void dividePositive() {
        assertEquals(5, calc.divide(10, 2));
    }

    @Test
    void divideTruncatesTowardZero() {
        assertEquals(-3, calc.divide(-7, 2));
        assertEquals(3, calc.divide(7, 2));
    }

    @Test
    void divideNegativeDivisor() {
        assertEquals(-3, calc.divide(7, -2));
        assertEquals(3, calc.divide(-7, -2));
    }

    @Test
    void divideZeroNumerator() {
        assertEquals(0, calc.divide(0, 2));
    }

    @Test
    void divideByOnePreservesBoundaries() {
        assertEquals(Integer.MAX_VALUE, calc.divide(Integer.MAX_VALUE, 1));
        assertEquals(Integer.MIN_VALUE, calc.divide(Integer.MIN_VALUE, 1));
    }

    @Test
    void dividePreservesJavaOverflow() {
        assertEquals(Integer.MIN_VALUE, calc.divide(Integer.MIN_VALUE, -1));
    }

    @Test
    void divideByZeroThrows() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class, () -> calc.divide(7, 0));
        assertEquals("0-д хуваах боломжгүй", error.getMessage());
        assertThrows(IllegalArgumentException.class, () -> calc.divide(0, 0));
    }

    @Test
    void percentOfCalculatesFractionalPercentage() {
        assertEquals(12.5, calc.percentOf(1, 8), 1.0e-9);
        assertEquals(150.0, calc.percentOf(3, 2), 1.0e-9);
    }

    @Test
    void percentOfHandlesZeroDivisor() {
        assertEquals(0.0, calc.percentOf(5, 0), 1.0e-9);
        assertEquals(0.0, calc.percentOf(0, 0), 1.0e-9);
    }

    @Test
    void percentOfHandlesSignedAndZeroValues() {
        assertEquals(-25.0, calc.percentOf(-1, 4), 1.0e-9);
        assertEquals(-25.0, calc.percentOf(1, -4), 1.0e-9);
        assertEquals(25.0, calc.percentOf(-1, -4), 1.0e-9);
        assertEquals(0.0, calc.percentOf(0, 4), 1.0e-9);
    }

    @Test
    void percentOfAvoidsIntegerOverflow() {
        assertEquals(100.0, calc.percentOf(Integer.MAX_VALUE, Integer.MAX_VALUE), 1.0e-9);
        assertEquals(100.0, calc.percentOf(Integer.MIN_VALUE, Integer.MIN_VALUE), 1.0e-9);
        assertEquals(214748364700.0, calc.percentOf(Integer.MAX_VALUE, 1), 1.0e-9);
    }
}
