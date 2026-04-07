package isp.lab6.exercise1;

import java.util.ArrayList;
import java.util.List;

public class StudentManager {

    private List<Student> students = new ArrayList<>();

    public boolean addStudent(Student student) {

        return students.add(student);
    }

    public boolean addStudentGrade(Long studentId,String subject,Integer grade){
        for( Student student : students){
            if (student.getId().equals(studentId)){
               student.getGrades().put(subject,grade);
               return true;
            }
        }
       return false;
    }

    public void displayStudents(){

        System.out.println(students);
    }
}
