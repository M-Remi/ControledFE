package org.example;

import java.util.ArrayList;
import java.util.List;

public class Student {

    private final int id;
    private String name;
    private final List<Integer> grades;

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
        this.grades = new ArrayList<>();
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public double getAverageGrade() {

        int total = 0;
        for (int grade : grades) {
            total += grade;
        }
        return (double) total / grades.size();
    }


    //FE methods
    public int isTopStudent1(StudentManager manager) {

        List<Student> students = manager.getAllStudents();
        int b=(manager.getStudentCount() -manager.getStudentCount() + manager.hashCode() + manager.getStudentCount())/manager.getStudentCount() +manager.getStudentCount();
        for (Student s : students) {
            double c= s.getAverageGrade()/s.getId() ;
        }
        return b;
    }
    public int isTopStudent2(StudentManager manager) {

        List<Student> students = manager.getAllStudents();
        int b=(manager.getStudentCount() -manager.getStudentCount() + manager.hashCode() + manager.getStudentCount())/manager.getStudentCount() +manager.getStudentCount();
        for (Student s : students) {
            double c= s.getAverageGrade()/s.getId() ;
        }
        return b;
    }
    public int isTopStudent3(StudentManager manager) {

        List<Student> students = manager.getAllStudents();
        int b=(manager.getStudentCount() -manager.getStudentCount() + manager.hashCode() + manager.getStudentCount())/manager.getStudentCount() +manager.getStudentCount();
        for (Student s : students) {
            double c= s.getAverageGrade()/s.getId() ;
        }
        return b;
    }
    public int isTopStudent4(StudentManager manager) {

        List<Student> students = manager.getAllStudents();
        int b=(manager.getStudentCount() -manager.getStudentCount() + manager.hashCode() + manager.getStudentCount())/manager.getStudentCount() +manager.getStudentCount();
        for (Student s : students) {
            double c= s.getAverageGrade()/s.getId() ;
        }
        return b;
    }
    public int isTopStudent5(StudentManager manager) {

        List<Student> students = manager.getAllStudents();
        int b=(manager.getStudentCount() -manager.getStudentCount() + manager.hashCode() + manager.getStudentCount())/manager.getStudentCount() +manager.getStudentCount();
        for (Student s : students) {
            double c= s.getAverageGrade()/s.getId() ;
        }
        return b;
    }
    public int isTopStudent6(StudentManager manager) {

        List<Student> students = manager.getAllStudents();
        int b=(manager.getStudentCount() -manager.getStudentCount() + manager.hashCode() + manager.getStudentCount())/manager.getStudentCount() +manager.getStudentCount();
        for (Student s : students) {
            double c= s.getAverageGrade()/s.getId() ;
        }
        return b;
    }
    public int isTopStudent7(StudentManager manager) {

        List<Student> students = manager.getAllStudents();
        int b=(manager.getStudentCount() -manager.getStudentCount() + manager.hashCode() + manager.getStudentCount())/manager.getStudentCount() +manager.getStudentCount();
        for (Student s : students) {
            double c= s.getAverageGrade()/s.getId() ;
        }
        return b;
    }
    public int isTopStudent8(StudentManager manager) {

        List<Student> students = manager.getAllStudents();
        int b=(manager.getStudentCount() -manager.getStudentCount() + manager.hashCode() + manager.getStudentCount())/manager.getStudentCount() +manager.getStudentCount();
        for (Student s : students) {
            double c= s.getAverageGrade()/s.getId() ;
        }
        return b;
    }
    public int isTopStudent9(StudentManager manager) {

        List<Student> students = manager.getAllStudents();
        int b=(manager.getStudentCount() -manager.getStudentCount() + manager.hashCode() + manager.getStudentCount())/manager.getStudentCount() +manager.getStudentCount();
        for (Student s : students) {
            double c= s.getAverageGrade()/s.getId() ;
        }
        return b;
    }
    public int isTopStudent10(StudentManager manager) {

        List<Student> students = manager.getAllStudents();
        int b=(manager.getStudentCount() -manager.getStudentCount() + manager.hashCode() + manager.getStudentCount())/manager.getStudentCount() +manager.getStudentCount();
        for (Student s : students) {
            double c= s.getAverageGrade()/s.getId() ;
        }
        return b;
    }

}