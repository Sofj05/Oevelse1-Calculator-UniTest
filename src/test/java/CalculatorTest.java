import org.example.Calculator;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {
    private Calculator calculator;

    @BeforeAll
    public  static void init() {
        System.out.println("Starting tests...");
    }

    @BeforeEach
    public void setUp() {
        calculator = new Calculator();
    }

    @Test
    public void testAdd() {
        calculator = new Calculator();
        assertEquals(5, calculator.add(2, 3));
    }

    @Test
    public void testSubtract() {
        calculator = new Calculator();
        assertEquals(1, calculator.subtract(3, 2));
    }

    @Test
    public void testMultiply() {
        calculator = new Calculator();
        assertEquals(6, calculator.multiply(2, 3));
    }

    @Test
    public void testDivide() {
        calculator = new Calculator();
        assertEquals(2, calculator.divide(6, 3));
    }

    @Test // Øvelse 1 - Gange et tal med sig selv
    public void testSquare() {
        calculator = new Calculator();
        assertEquals(4, calculator.square(2));
    }

   @Test // Øvelse 2 - Test-Driven Development
   public void testPower() {
        calculator = new Calculator();
        assertEquals(8, calculator.power (2, 3));
   }

   @Test // Øvelse 3 - Håndtering af undtagelser
   public void testSqrt() {
        calculator = new Calculator();
        assertEquals(2, calculator.sqrt(4));

        Exception exception = assertThrows(IllegalArgumentException.class, () -> calculator.sqrt(-4));
        assertEquals("Negative numbers is not allowed", exception.getMessage());
   }

   // Øvelse 1 - Opgave 1:

   @Test // To positive tal
    void add_twoPositiveNumbers_returnsSum() {
        int result = calculator.add(5, 7);
        assertEquals(12, result);
   }

    @Test // To negative tal
    void add_twoNegativeNumbers_returnsSum() {
        int result = calculator.add(-3, -8);
        assertEquals(-11, result);
    }

    @Test // Et tal og 0
    void add_withZero_returnsPtherNumber() {
        int result = calculator.add(10, 0);
        assertEquals(10, result);
    }

    // Øvelse 1 - Opgave 2:

    @Test // Normal division
    void divide_normalValues_returnsQuotient() {
        assertEquals(5, calculator.divide(10,2));
    }

    @Test //Division med 0
    void divide_byZero_throwsIllegalArgumentException() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class, () -> calculator.divide(10, 0));
        assertEquals("Division by zero is not allowed", ex.getMessage());
    }

    @Test // Hvis n er 0
    void firstNPositiveNumbers_nIs0_returnsEmptyArray() {
        int [] expected = {};
        int [] actual = calculator.firstNPositiveNumbers(0);

        assertArrayEquals(expected, actual);
    }

    @Test // Hvis n er 5
    void firstNPositiveNumbers_nIs5_returns1to5() {
        int [] expected = {1, 2, 3, 4, 5};
        int [] actual = calculator.firstNPositiveNumbers(5);

        assertArrayEquals(expected, actual);
    }

    // Ekstra opgaver i øvelse 1
    @Test // n = 1
    void firstNPositiveNumbers_nIs1_returns1() {
        int [] expected = {1};
        int [] actual = calculator.firstNPositiveNumbers(1);

        assertArrayEquals(expected, actual);
    }

    @Test // n = 10
    void firstNPositiveNumbers_nIs10_returns1to10() {
        int [] expected = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int [] actual = calculator.firstNPositiveNumbers(10);

        assertArrayEquals(expected, actual);
    }

    @Test // Negativt n (vælger at kaste exception)
    void firstNPositiveNumbers_negativeN_throwsException() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> calculator.firstNPositiveNumbers(-3));

        assertEquals("n must not be negative", ex.getMessage());
    }

    @AfterEach
    public  void tearDown() {
        calculator = null;
    }

    @AfterAll
    public static void cleanUp() {
        System.out.println("All teste are finished!");
    }
}
