package day5;

import java.util.Scanner;

public class Grades {

    private static int[] grades;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("Enter the number of grades:");

        int numberOfGrades = scanner.nextInt();

        grades = new int[numberOfGrades];

        getGrades();

        printGrades();

        System.out.println("The average is " + calculateAvg());
        System.out.println("The highest grade is " + getHighest());
    }

    public static void getGrades() {

        for (int i = 0; i < grades.length; i++) {
            System.out.println("Enter grade " + (i + 1) + ":");
            grades[i] = scanner.nextInt();
        }
    }

    public static int calculateSum() {

        int total = 0;

        for (int grade : grades) {
            total += grade;
        }

        return total;
    }

    public static double calculateAvg() {
        return (double) calculateSum() / grades.length;
    }

    public static int getHighest() {

        int highest = grades[0];

        for (int grade : grades) {

            if (grade > highest) {
                highest = grade;
            }
        }

        return highest;
    }

    public static void printGrades() {

        System.out.println("Grades:");

        for (int grade : grades) {
            System.out.println(grade);
        }
    }
}