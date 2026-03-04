/*
 *  Programmer Name:        Mari xxxxxxx
 *  Class and Semester:     CIS 1xx8 Section 005 Spring 2024
 *  Date:                   Monday, Febuary 5, 2024
 *  Name:                   grades
 *  Description:            Users will provide some information about their performance during the semester 
 *                          and the program will output the students' weighted semester average according
 *                          to some rules that follow.
 */

import java.util.Scanner;

public class Grades {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt the user for weights
        System.out.print("Homework weight? ");
        int homeworkWeight = scanner.nextInt();

        //  weight of Exam 2
        int exam1Weight = getExamWeight(scanner, homeworkWeight);
        int exam2Weight = 100 - homeworkWeight - exam1Weight;

        // Homework
        System.out.println("\nHomework:");
        int numAssignments = getPositiveInput(scanner, "Number of assignments? ", "Please enter a positive number of assignments.");
        double avgHomeworkGrade = getNonNegativeInput(scanner, "Average Homework grade? ", "Please enter a positive average homework grade.");

        // Calculate Course Grade
        double courseGrade = calculateCourseGrade(homeworkWeight, exam1Weight, avgHomeworkGrade, numAssignments, scanner);

        // final result
        System.out.println("\nCourse grade = " + courseGrade);
    }

    // weight of Exam 1
    private static int getExamWeight(Scanner scanner, int homeworkWeight) {
        System.out.print("Exam 1 weight? ");
        return scanner.nextInt();
    }

    // gets positive input with a prompt and error message
    private static int getPositiveInput(Scanner scanner, String prompt, String errorMessage) {
        int input;
        while (true) {
            System.out.print(prompt);
            input = scanner.nextInt();
            if (input > 0) {
                break;
            }
            System.out.println(errorMessage);
        }
        return input;
    }

    // similar purpose to last function
    private static double getNonNegativeInput(Scanner scanner, String prompt, String errorMessage) {
        double input;
        while (true) {
            System.out.print(prompt);
            input = Math.max(scanner.nextDouble(), 0);
            if (input >= 0) {
                break;
            }
            System.out.println(errorMessage);
        }
        return input;
    }

    // Function to calculate the course grade
    private static double calculateCourseGrade(int homeworkWeight, int exam1Weight, double avgHomeworkGrade, int numAssignments, Scanner scanner) {
        // Homework calculations
        int maxHomeworkPoints = numAssignments * 10;
        int lateDaysUsed = getPositiveInput(scanner, "How many late days were used? ", "Please enter a positive number of late days.");
        int lateDayPenalty = (lateDaysUsed > numAssignments / 2) ? 10 : 0;
        int extraCredit = (lateDaysUsed == 0) ? 5 : 0;
        int labsAttended = getPositiveInput(scanner, "Labs attended? ", "Please enter a positive number of labs.");
        int labsPoints = Math.min(labsAttended * 4, 40);
        int homeworkTotalPoints = Math.min((int) (avgHomeworkGrade * numAssignments) + labsPoints - lateDayPenalty + extraCredit, maxHomeworkPoints);

        // Print Homework details
        System.out.println("Total points = " + homeworkTotalPoints + " / " + maxHomeworkPoints);

        // Calculate Weighted Homework Score
        double weightedHomeworkScore = (double) homeworkWeight * homeworkTotalPoints / maxHomeworkPoints;
        System.out.println("Weighted score = " + weightedHomeworkScore);

        // Exam 1 calculations
        int exam1Score = getExamScore(scanner, "Exam 1");
        int exam1Curve = getPositiveInput(scanner, "Curve for Exam 1? ", "Please enter a positive curve for Exam 1.");
        int exam1TotalPoints = Math.min(exam1Score + exam1Curve, 100);
        double weightedExam1Score = (double) exam1Weight * exam1TotalPoints / 100;

        // Print Exam 1 details
        System.out.println("Total points = " + exam1TotalPoints + " / 100");
        System.out.println("Weighted score = " + weightedExam1Score);

        // Exam 2 calculations
        int exam2Score = getExamScore(scanner, "Exam 2");
        int exam2Curve = getPositiveInput(scanner, "Curve for Exam 2? ", "Please enter a positive curve for Exam 2.");
        int exam2TotalPoints = Math.min(exam2Score + exam2Curve, 100);
        double weightedExam2Score = ((double) (100 - homeworkWeight - exam1Weight) * exam2TotalPoints) / 100;

        // Print Exam 2 details
        System.out.println("Total points = " + exam2TotalPoints + " / 100");
        System.out.println("Weighted score = " + weightedExam2Score);

        
        double courseGrade = weightedHomeworkScore + weightedExam1Score + weightedExam2Score;

        return courseGrade;
    }

    // gets the exam score with input validation
    private static int getExamScore(Scanner scanner, String examName) {
        int examScore;
        while (true) {
            System.out.print(examName + " score? ");
            examScore = getPositiveInput(scanner, "", "Please enter a positive score for " + examName + ".");
            if (examScore <= 100) {
                break;
            }
            System.out.println("Score cannot exceed 100.");
        }
        return examScore;
    }
    
}


