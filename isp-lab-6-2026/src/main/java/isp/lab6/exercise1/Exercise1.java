package isp.lab6.exercise1;

public class Exercise1 {
    public static void main(String[] args) {

        Student student1 = new Student(1L, "John");
        Student student2 = new Student(1L, "Jack");
        StudentManager studentManager = new StudentManager();
        studentManager.addStudent(student1);
        studentManager.addStudent(student2);

        studentManager.addStundentGrades(1L, "Info", 10);
        studentManager.addStundentGrades(1L, "Math", 9);
        studentManager.addStundentGrades(1L, "Info", 8);
        studentManager.displayAllStudents();

    }
}
