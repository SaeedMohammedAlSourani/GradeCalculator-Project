/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package grade.calculator;

/**
 *
 * @author hp
 */
public class GradeCalculator {

    // 1. Convert percentage to letter grade
    public String getLetterGrade(double percentage) {
        if (percentage >= 90) {
            return "A";
        } else if (percentage >= 80) {
            return "B";
        } else if (percentage >= 70) {
            return "C";
        } else if (percentage >= 60) {
            return "D";
        } else {
            return "F";
        }
    }

    // 2. Check if passing (>= 60%)
    public boolean isPassing(double percentage) {
        return percentage >= 60;
    }

    // 3. Calculate average of array of grades
    public double calculateAverage(double[] grades) {
        // Edge Case: Check for empty or null array
        if (grades == null || grades.length == 0) {
            return 0.0;
        }

        double sum = 0;
        for (double grade : grades) {
            sum += grade;
        }
        return sum / grades.length;
    }
}
