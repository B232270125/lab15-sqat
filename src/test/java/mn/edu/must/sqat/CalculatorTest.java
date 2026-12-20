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
    @DisplayName("multiply: эерэг тоонууд")
    void multiplyPositive() {
        assertEquals(12, calc.multiply(3, 4));
    }

    @Test
    @DisplayName("multiply: тэгээр үржих")
    void multiplyByZero() {
        assertEquals(0, calc.multiply(5, 0));
    }

    @Test
    @DisplayName("multiply: сөрөг тоо")
    void multiplyNegative() {
        assertEquals(-6, calc.multiply(-2, 3));
    }

    @Test
    @DisplayName("divide: энгийн тохиолдол")
    void divideBasic() {
        assertEquals(5, calc.divide(10, 2));
    }

    @Test
    @DisplayName("divide: таслагдах хуваалт (эерэг)")
    void divideTruncatesPositive() {
        assertEquals(3, calc.divide(7, 2));
    }

    @Test
    @DisplayName("divide: таслагдах хуваалт (сөрөг, тэг рүү)")
    void divideTruncatesNegative() {
        assertEquals(-3, calc.divide(-7, 2));
    }

    @Test
    @DisplayName("divide: 0-ийг хуваах нь 0")
    void divideZeroNumerator() {
        assertEquals(0, calc.divide(0, 5));
    }

    @Test
    @DisplayName("divide: 0-д хуваахад алдаа шидэх")
    void divideByZeroThrows() {
        assertThrows(IllegalArgumentException.class, () -> calc.divide(5, 0));
    }

    @Test
    @DisplayName("divide: сөрөг хуваагч")
    void divideNegativeDivisor() {
        assertEquals(-3, calc.divide(7, -2));
    }

    @Test
    @DisplayName("divide: MIN_VALUE / -1 overflow")
    void divideMinValueByMinusOne() {
        assertEquals(Integer.MIN_VALUE, calc.divide(Integer.MIN_VALUE, -1));
    }

    @Test
    @DisplayName("percentOf: энгийн хувь")
    void percentOfBasic() {
        assertEquals(25.0, calc.percentOf(1, 4), 0.0001);
    }

    @Test
    @DisplayName("percentOf: тоологч 0")
    void percentOfZeroNumerator() {
        assertEquals(0.0, calc.percentOf(0, 5), 0.0001);
    }

    @Test
    @DisplayName("percentOf: хуваагч 0 үед 0 буцаана")
    void percentOfZeroDivisor() {
        assertEquals(0.0, calc.percentOf(5, 0), 0.0001);
    }
}
