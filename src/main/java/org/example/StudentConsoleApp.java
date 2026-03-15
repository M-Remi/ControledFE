package org.example;

import java.util.List;
import java.util.Scanner;

public class StudentConsoleApp {

    private final StudentManager manager;
    private final StudentStatistics statistics;

    public StudentConsoleApp() {
        manager = new StudentManager();
        statistics = new StudentStatistics(manager);
    }

    public void start() {
        manager.generateSampleData();
        printMenu();
        handleUserInput();
    }

    private void printMenu() {
        System.out.println("==== Student Management Console ====");
        System.out.println("1. View all students");
        System.out.println("2. View statistics report");

    }

    private void handleUserInput() {

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {

            System.out.print("Select option: ");
            int option = scanner.nextInt();

            switch (option) {

                case 1:
                    displayStudents();
                    break;

                case 2:
                    statistics.printSummaryReport();
                    running = false;
                    break;

                case 3:
                    statistics.printRankingTable();
                    break;


                default:
                    System.out.println("Invalid option.");
            }
        }

        scanner.close();
    }

    private void displayStudents() {

        List<Student> students = manager.getAllStudents();

        for (Student student : students) {
            System.out.println(
                    student.getId() + " - " +
                            student.getName() + " | Avg: " +
                            student.getAverageGrade()
            );
        }


    }

    public static void main(String[] args) {

        StudentConsoleApp app = new StudentConsoleApp();
        app.start();
    }
}