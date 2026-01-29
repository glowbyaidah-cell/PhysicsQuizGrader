/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.physicsquizgrader;

import java.util.Scanner;

/**
 *
 * @author VALENTINE BIRUNGI
 */
public class PhysicsQuizGrader {

public static void main(String[] args) {
    try (Scanner scanner = new Scanner(System.in)) {
        int[] gradeCount = new int[10]; // indices 1 to 9

        System.out.println("Physics Quiz Grading System (Max 100)");
        
        // Modified version: 5 students using while loop
        int studentNumber = 1;
        while (studentNumber <= 5) {
            System.out.print("\nEnter score for Student " + studentNumber + " (0-100): ");
            double score;
            try {
                score = scanner.nextDouble();
            } catch (Exception e) {
                System.out.println("Invalid input! Enter a number.");
                scanner.nextLine(); // clear invalid input
                continue;
            }

            if (score < 0 || score > 100) {
                System.out.println("Score must be between 0 and 100. Try again.");
                continue;
            }

            int grade = getGradeFromScore(score);
            String remark = getRemark(grade);

            System.out.printf("Score: %.0f | Grade: %d | Remark: %s%n", score, grade, remark);
            gradeCount[grade]++;

            studentNumber++;
        }

        // Summary after 5 students
        System.out.println("\n===== GRADE SUMMARY =====");
        System.out.println("Grade | Remark | Count");
        for (int g = 1; g <= 9; g++) {
            System.out.printf("%5d | %6s | %d%n", g, getRemark(g), gradeCount[g]);
        }
    } // indices 1 to 9
    }

    private static int getGradeFromScore(double score) {
        if (score >= 80 && score <= 100) return 1;
        else if (score >= 75) return 2;
        else if (score >= 66) return 3;
        else if (score >= 60) return 4;
        else if (score >= 50) return 5;
        else if (score >= 45) return 6;
        else if (score >= 35) return 7;
        else if (score >= 30) return 8;
        else return 9;
    }

    private static String getRemark(int grade) {
        return switch (grade) {
            case 1 -> "D1";
            case 2 -> "D2";
            case 3 -> "C3";
            case 4 -> "C4";
            case 5 -> "C5";
            case 6 -> "C6";
            case 7 -> "P7";
            case 8 -> "P8";
            case 9 -> "F";
            default -> "Error";
        };
    } 
}
