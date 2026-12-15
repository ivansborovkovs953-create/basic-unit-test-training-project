package lv.bootcamp.shelter.task1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Task 1: Pure logic tests
 * <p>
 * Practice:
 * - Arrange-Act-Assert pattern
 * - Good test naming
 * - assertEquals for return values
 * - assertThrows for invalid input
 * <p>
 * Instructions:
 * Write tests for AgeCalculator. Each TODO describes one test to write.
 * Remove the TODO comments as you implement each test.
 */
@DisplayName("AgeCalculator")
class AgeCalculatorTest {

    private AgeCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new AgeCalculator();
    }

    // --- toMonths() ---

    @Test
    @DisplayName("toMonths: 0 years returns 0 months")
    void shouldReturnZeroMonthsForZeroYears() {
        // TODO: Arrange — nothing extra needed (calculator is set up in @BeforeEach)
        // TODO: Act — call calculator.toMonths(0)
        // TODO: Assert — assertEquals(0, result)
        int months = calculator.toMonths(0);
        assertEquals(0, months);
    }

    @Test
    @DisplayName("toMonths: positive years returns correct months")
    void shouldConvertPositiveYearsToMonths() {
        // TODO: Test that 3 years = 36 months
        assertEquals(36, calculator.toMonths(3));
    }

    @Test
    @DisplayName("toMonths: negative years throws IllegalArgumentException")
    void shouldThrowForNegativeYears() {
        // TODO: Use assertThrows to verify that toMonths(-1) throws IllegalArgumentException
        // TODO: Optionally check the exception message contains "negative"
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> calculator.toMonths(-1));

        assertTrue(
                exception.getMessage().contains("negative")
        );
    }

    // --- dogToHumanYears() ---

    @Test
    @DisplayName("dogToHumanYears: age 0 returns 0")
    void shouldReturnZeroHumanYearsForPuppy() {
        // TODO: Test that dogToHumanYears(0) returns 0
        int humanYears = calculator.dogToHumanYears(0);
        assertEquals(0, humanYears);
    }

    @Test
    @DisplayName("dogToHumanYears: age 1 returns 15")
    void shouldReturnFifteenForOneYearOldDog() {
        // TODO: Test that dogToHumanYears(1) returns 15
        int humanYears = calculator.dogToHumanYears(1);
        assertEquals(15, humanYears);
    }

    @Test
    @DisplayName("dogToHumanYears: age 2 returns 24")
    void shouldReturnTwentyFourForTwoYearOldDog() {
        // TODO: Test that dogToHumanYears(2) returns 24
        int humanYears = calculator.dogToHumanYears(2);
        assertEquals(24, humanYears);
    }

    @Test
    @DisplayName("dogToHumanYears: age 5 returns 39")
    void shouldCalculateCorrectlyForOlderDog() {
        // TODO: Test that dogToHumanYears(5) returns 24 + (5-2)*5 = 39
        int humanYears = calculator.dogToHumanYears(5);
        assertEquals(39, humanYears);
    }

    @Test
    @DisplayName("dogToHumanYears: negative age throws IllegalArgumentException")
    void shouldThrowForNegativeDogAge() {
        // TODO: Use assertThrows for negative input
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> calculator.dogToHumanYears(-1)
        );
        assertTrue(exception.getMessage().contains("negative"));
    }

    // --- isBaby() ---

    @Test
    @DisplayName("isBaby: age 0 returns true")
    void shouldReturnTrueForAgZero() {
        // TODO: Test that isBaby(0) returns true
        boolean baby = calculator.isBaby(0);
        assertTrue(baby);
    }

    @Test
    @DisplayName("isBaby: age 1 returns false")
    void shouldReturnFalseForAgeOne() {
        // TODO: Test that isBaby(1) returns false
        boolean baby = calculator.isBaby(1);
        assertFalse(baby);
    }
}
