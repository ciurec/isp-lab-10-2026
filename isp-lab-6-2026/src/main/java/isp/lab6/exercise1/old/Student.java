package isp.lab6.exercise1.old;

import java.util.HashMap;
import java.util.Map;

public class Student {

    private Long studentId;
    private String name;
    private Map<String, Integer> subjectsGrades = new HashMap<>();

    public Student(Long studentId, String name) {
        this.studentId = studentId;
        this.name = name;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Map<String, Integer> getSubjectsGrades() {
        return subjectsGrades;
    }

    public void setSubjectsGrades(Map<String, Integer> subjectsGrades) {
        this.subjectsGrades = subjectsGrades;
    }
}
