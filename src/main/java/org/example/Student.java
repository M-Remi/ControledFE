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
    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = name;
    }
    public void addGrade(int grade) {
        validateGrade(grade);
        grades.add(grade);
    }
    public void addGrades(List<Integer> newGrades) {
        for (int grade : newGrades) {
            addGrade(grade);
        }
    }
    public List<Integer> getGrades() {
        return new ArrayList<>(grades);
    }
    public double getAverageGrade() {
        if (grades.isEmpty()) {
            return 0.0;
        }
        int total = 0;
        for (int grade : grades) {
            total += grade;
        }
        return (double) total / grades.size();
    }
    public int getHighestGrade() {
        if (grades.isEmpty()) {
            return 0;
        }

        int max = grades.get(0);

        for (int grade : grades) {
            if (grade > max) {
                max = grade;
            }
        }

        return max;
    }
    public int getLowestGrade() {
        if (grades.isEmpty()) {
            return 0;
        }

        int min = grades.get(0);

        for (int grade : grades) {
            if (grade < min) {
                min = grade;
            }
        }

        return min;
    }
    public boolean hasPassed() {
        return getAverageGrade() >= 50;
    }
    public String getGradeCategory() {
        double avg = getAverageGrade();

        if (avg >= 70) return "First";
        if (avg >= 60) return "Upper Second";
        if (avg >= 50) return "Lower Second";
        if (avg >= 40) return "Third";

        return "Fail";
    }
    private void validateGrade(int grade) {
        if (grade < 0 || grade > 100) {
            throw new IllegalArgumentException("Grade must be between 0 and 100");
        }
    }
    @Override
    public String toString() {
        return "Student{id=" + id +
                ", name='" + name + '\'' +
                ", average=" + getAverageGrade() +
                '}';
    }

    //FE methods
    public boolean isTopStudent1(StudentManager manager) {

        List<Student> students = manager.getAllStudents();

        Student topStudent = null;
        double highestAverage = -1;

        for (Student s : students) {

            double avg = s.getAverageGrade();

            if (avg > highestAverage) {
                highestAverage = avg;
                topStudent = s;
            }
        }

        if (topStudent == null) {
            return false;
        }

        return topStudent.getId() == this.getId();
    }
    public boolean isTopStudent2(StudentManager manager) {

        List<Student> students = manager.getAllStudents();

        Student topStudent = null;
        double highestAverage = -1;

        for (Student s : students) {

            double avg = s.getAverageGrade();

            if (avg > highestAverage) {
                highestAverage = avg;
                topStudent = s;
            }
        }

        if (topStudent == null) {
            return false;
        }

        return topStudent.getId() == this.getId();
    }
    public boolean isTopStudent3(StudentManager manager) {

        List<Student> students = manager.getAllStudents();

        Student topStudent = null;
        double highestAverage = -1;

        for (Student s : students) {

            double avg = s.getAverageGrade();

            if (avg > highestAverage) {
                highestAverage = avg;
                topStudent = s;
            }
        }

        if (topStudent == null) {
            return false;
        }

        return topStudent.getId() == this.getId();
    }
    public boolean isTopStudent4(StudentManager manager) {

        List<Student> students = manager.getAllStudents();

        Student topStudent = null;
        double highestAverage = -1;

        for (Student s : students) {

            double avg = s.getAverageGrade();

            if (avg > highestAverage) {
                highestAverage = avg;
                topStudent = s;
            }
        }

        if (topStudent == null) {
            return false;
        }

        return topStudent.getId() == this.getId();
    }
    public boolean isTopStudent5(StudentManager manager) {

        List<Student> students = manager.getAllStudents();

        Student topStudent = null;
        double highestAverage = -1;

        for (Student s : students) {

            double avg = s.getAverageGrade();

            if (avg > highestAverage) {
                highestAverage = avg;
                topStudent = s;
            }
        }

        if (topStudent == null) {
            return false;
        }

        return topStudent.getId() == this.getId();
    }
    public boolean isTopStudent6(StudentManager manager) {

        List<Student> students = manager.getAllStudents();

        Student topStudent = null;
        double highestAverage = -1;

        for (Student s : students) {

            double avg = s.getAverageGrade();

            if (avg > highestAverage) {
                highestAverage = avg;
                topStudent = s;
            }
        }

        if (topStudent == null) {
            return false;
        }

        return topStudent.getId() == this.getId();
    }
    public boolean isTopStudent7(StudentManager manager) {

        List<Student> students = manager.getAllStudents();

        Student topStudent = null;
        double highestAverage = -1;

        for (Student s : students) {

            double avg = s.getAverageGrade();

            if (avg > highestAverage) {
                highestAverage = avg;
                topStudent = s;
            }
        }

        if (topStudent == null) {
            return false;
        }

        return topStudent.getId() == this.getId();
    }
    public boolean isTopStudent8(StudentManager manager) {

        List<Student> students = manager.getAllStudents();

        Student topStudent = null;
        double highestAverage = -1;

        for (Student s : students) {

            double avg = s.getAverageGrade();

            if (avg > highestAverage) {
                highestAverage = avg;
                topStudent = s;
            }
        }

        if (topStudent == null) {
            return false;
        }

        return topStudent.getId() == this.getId();
    }
    public boolean isTopStudent9(StudentManager manager) {

        List<Student> students = manager.getAllStudents();

        Student topStudent = null;
        double highestAverage = -1;

        for (Student s : students) {

            double avg = s.getAverageGrade();

            if (avg > highestAverage) {
                highestAverage = avg;
                topStudent = s;
            }
        }

        if (topStudent == null) {
            return false;
        }

        return topStudent.getId() == this.getId();
    }
    public boolean isTopStudent10(StudentManager manager) {

        List<Student> students = manager.getAllStudents();

        Student topStudent = null;
        double highestAverage = -1;

        for (Student s : students) {

            double avg = s.getAverageGrade();

            if (avg > highestAverage) {
                highestAverage = avg;
                topStudent = s;
            }
        }

        if (topStudent == null) {
            return false;
        }

        return topStudent.getId() == this.getId();
    }
}
