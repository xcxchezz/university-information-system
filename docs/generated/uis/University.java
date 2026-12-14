package uis;

import java.time.LocalDate;
import java.util.List;

public class University {
    private List<Faculty> faculties;
    private List<Employee> employees;
    private List<Project> projects;
    private List<Course> courses;
    public void registerParticipation(int employeeId, String projectName, int hours) {
        throw new UnsupportedOperationException();
    }
    public void assignCourse(int employeeId, int courseId) {
        throw new UnsupportedOperationException();
    }
    public void attach(int employeeId, String institute) {
        throw new UnsupportedOperationException();
    }
}
