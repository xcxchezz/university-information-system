package uis;

import java.time.LocalDate;
import java.util.List;

public class Lecturer extends ResearchAssociate {
    private List<Course> courses;
    public void teach(Course course) {
        throw new UnsupportedOperationException();
    }
}
