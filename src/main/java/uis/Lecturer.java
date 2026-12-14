package uis;

import java.time.LocalDate;
import java.util.List;

public class Lecturer extends ResearchAssociate {
    final List<Course> courses = new java.util.ArrayList<>();

    public Lecturer(int ssNo, String name, String email, String fieldOfStudy, Institute institute) {
        super(ssNo, name, email, fieldOfStudy, institute);
    }

    public void teach(Course course) {
        if (courses.contains(course)) throw new IllegalArgumentException("Курс уже назначен");
        courses.add(course);
    }
}
