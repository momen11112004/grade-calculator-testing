package com.moumen;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GradeCalculatorTest {

    @Test
    public void testLetterGradeA() {
        // ARRANGE
        GradeCalculator calc = new GradeCalculator();

        // ACT
        String result = calc.getLetterGrade(95);

        // ASSERT
        assertEquals("A", result);
    }

    @Test
    public void testLetterGradeF() {
        GradeCalculator calc = new GradeCalculator();
        assertEquals("F", calc.getLetterGrade(50));
    }

    // =========================
    // Tests for isPassing
    // =========================

    @Test
    public void testPassingGrade() {
        GradeCalculator calc = new GradeCalculator();
        assertTrue(calc.isPassing(75));
    }

    @Test
    public void testFailingGrade() {
        GradeCalculator calc = new GradeCalculator();
        assertFalse(calc.isPassing(59));
    }

    // =========================
    // Tests for calculateAverage
    // =========================

    @Test
    public void testCalculateAverageNormal() {
        GradeCalculator calc = new GradeCalculator();
        double[] grades = {80, 90, 100};

        double result = calc.calculateAverage(grades);

        assertEquals(90, result);
    }

    @Test
    public void testCalculateAverageEmptyArray() {
        GradeCalculator calc = new GradeCalculator();
        double[] grades = {};

        double result = calc.calculateAverage(grades);

        assertEquals(0, result);
    }
}
