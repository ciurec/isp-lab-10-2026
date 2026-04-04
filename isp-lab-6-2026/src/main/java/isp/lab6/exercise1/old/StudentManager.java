package isp.lab6.exercise1.old;

import java.util.ArrayList;
import java.util.List;

public class StudentManager {

    private List<Student> students = new ArrayList<>();

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    public boolean addStudent(Student student) {
        return students.add(student);
    }

    public boolean addStundentGrades(Long studentId, String subject, Integer grade) {
        for (Student student : students) {
            if (student.getStudentId().equals(studentId)) {
                student.getSubjectsGrades().put(subject, grade);
                return true;
            }
        }
        return false;
    }

    public boolean removeStudent(Long studentId) {
        return students.removeIf(student -> student.getStudentId().equals(studentId));
    }

    public boolean updateStudentInfo(Long studentId, String newName) {
        for (Student student : students) {
            if (student.getStudentId().equals(studentId)) {
                student.setName(newName);
                return true;
            }
        }
        return false;
    }

    public void displayStudents() {
        for (Student student : students) {
            System.out.println("Student ID: " + student.getStudentId());
            System.out.println("Name: " + student.getName());
            System.out.println("Subjects and Grades: " + student.getSubjectsGrades());
            System.out.println("-----------------------------");
        }
    }
}
