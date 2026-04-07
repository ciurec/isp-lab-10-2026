package isp.lab6.exercise1;

import java.util.HashMap;
import java.util.Map;

public class Student {

    private Long id;
    private String name;
    private Map<String, Integer> grades = new HashMap<>();

    public Student(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Map<String, Integer> getGrades() {
        return grades;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", grades=" + grades +
                '}';
    }
}
