package isp.lab6.exercise1;

public class Exercise1 {
    public static void main(String[] args) {

        Student student1 = new Student(1L, "Alice");
        StudentManager studentManager = new StudentManager();
        studentManager.addStudent(student1);
        studentManager.addStudentGrade(1L, "Info", 10);
        studentManager.displayStudents();
    }
}
