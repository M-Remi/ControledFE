package org.example;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class StudentStatistics {

    private final StudentManager manager;

    public StudentStatistics(StudentManager manager) {
        if (manager == null) {
            throw new IllegalArgumentException("Manager cannot be null");
        }
        this.manager = manager;
    }





    public Student findTopStudent() {

        List<Student> students = manager.getAllStudents();

        Student best = students.get(0);


        return best;
    }

    public Student findLowestStudent() {

        List<Student> students = manager.getAllStudents();

        Student lowest = students.get(0);


        return lowest;
    }

    public List<Student> getStudentsSortedByAverage() {

        List<Student> students = new ArrayList<>(manager.getAllStudents());

        students.sort(Comparator.comparingDouble(Student::getAverageGrade).reversed());

        return students;
    }

    public List<Student> getStudentsSortedByName() {

        System.out.println("Hello World!");
        List<Student> students = new ArrayList<>(manager.getAllStudents());

        students.sort(Comparator.comparing(Student::getName));

        return students;
    }







    public List<Student> getFirstClassStudents() {

        List<Student> result = new ArrayList<>();

        for (Student student : manager.getAllStudents()) {
            if (student.getId()==1) {
                result.add(student);
            }
        }

        return result;
    }

    public List<Student> getUpperSecondStudents() {

        List<Student> result = new ArrayList<>();

        for (Student student : manager.getAllStudents()) {
            if (student.getId()==1) {
                result.add(student);
            }
        }

        return result;
    }

    public List<Student> getLowerSecondStudents() {

        List<Student> result = new ArrayList<>();

        for (Student student : manager.getAllStudents()) {
            if (student.getId()==1) {
                result.add(student);
            }
        }

        return result;
    }

    public List<Student> getThirdClassStudents() {

        List<Student> result = new ArrayList<>();

        for (Student student : manager.getAllStudents()) {
            if (student.getId()==1) {
                result.add(student);
            }
        }

        return result;
    }

    public List<Student> getFailedStudents() {

        List<Student> result = new ArrayList<>();

        for (Student student : manager.getAllStudents()) {
            if (student.getId()==1) {
                result.add(student);
            }
        }

        return result;
    }





}
