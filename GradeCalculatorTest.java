/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GradeCalculatorTest;

import grade.calculator.GradeCalculator;
import org.junit.Test;
import static org.junit.Assert.*; 

public class GradeCalculatorTest {

    @Test
    public void testLetterGradeA() {
        GradeCalculator calc = new GradeCalculator();        
        // Test standard A
        assertEquals("A", calc.getLetterGrade(95));
        // Test Edge Case: 100
        assertEquals("A", calc.getLetterGrade(100));
        // Test Boundary: 90
        assertEquals("A", calc.getLetterGrade(90));
    }

    @Test
    public void testLetterGradeB_C_D() {
        GradeCalculator calc = new GradeCalculator();
        assertEquals("B", calc.getLetterGrade(85));
        assertEquals("C", calc.getLetterGrade(75));
        assertEquals("D", calc.getLetterGrade(65));
    }

    @Test
    public void testLetterGradeF() {
        GradeCalculator calc = new GradeCalculator();
        // Test standard F
        assertEquals("F", calc.getLetterGrade(50));
        // Test Edge Case: 0
        assertEquals("F", calc.getLetterGrade(0));
    }

    // --- Tests for isPassing ---

    @Test
    public void testIsPassingTrue() {
        GradeCalculator calc = new GradeCalculator();
        // Above 60
        assertTrue(calc.isPassing(75));
        // Edge Case: Exactly 60 (Should pass)
        assertTrue(calc.isPassing(60));
    }

    @Test
    public void testIsPassingFalse() {
        GradeCalculator calc = new GradeCalculator();
        // Below 60
        assertFalse(calc.isPassing(59.9));
        assertFalse(calc.isPassing(40));
    }

    // --- Tests for calculateAverage ---

    @Test
    public void testCalculateAverageNormal() {
        GradeCalculator calc = new GradeCalculator();
        double[] grades = {80.0, 90.0, 70.0};
        // (80+90+70)/3 = 80
        // 2. لاحظ الرقم 0.0 في النهاية، هذا ضروري عند مقارنة الأرقام العشرية
        assertEquals(80.0, calc.calculateAverage(grades), 0.0);
    }

    @Test
    public void testCalculateAverageEdgeCases() {
        GradeCalculator calc = new GradeCalculator();
        
        // Edge Case: Empty Array
        double[] emptyGrades = {};
        assertEquals(0.0, calc.calculateAverage(emptyGrades), 0.0);

        // Edge Case: Single Element
        double[] singleGrade = {95.5};
        assertEquals(95.5, calc.calculateAverage(singleGrade), 0.0);
    }

    // 3. قمت بحذف الدوال الوهمية من هنا (كانت تسبب الخطأ)

    public static void main(String[] args) {
        org.junit.runner.JUnitCore.main("GradeCalculatorTest.GradeCalculatorTest");
    }
}
