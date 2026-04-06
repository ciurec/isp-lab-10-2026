package isp.lab6.exercise1;

import java.util.ArrayList;
import java.util.List;

public class StudentManager {

    private List<Student> students = new ArrayList<>();

    public boolean addStudent(Student student) {
        return students.add(student);
    }

    public boolean removeStudent(Student student) {
        return students.remove(student);
    }

    public Double calculateAverage(Long studentId) {

        Double sumOfGrades = 0.0;
        Integer numberOfSubjects = 0;

        for (Student student : students) {
            if (student.getId().equals(studentId)) {

                for (Integer grades : student.getStudentGrades().values()) {
                    sumOfGrades += grades;
                    numberOfSubjects++;
                }
            }
        }
        return numberOfSubjects.equals(0) ? 0.0 : sumOfGrades / numberOfSubjects;

    }

    public boolean addStundentGrades(Long studentId, String subject, Integer grade) {

        for (Student student : students) {
            if (student.getId().equals(studentId)) {
                student.getStudentGrades().put(subject, grade);
                return true;
            }
        }
        return false;
    }

    public void displayAllStudents() {
        System.out.println(students);
    }
}
