package uis;

import java.time.LocalDate;
import java.util.List;

public class ResearchAssociate extends Employee {
    private String fieldOfStudy;
    private List<Institute> institutes;
    public void join(Institute institute) {
        throw new UnsupportedOperationException();
    }
}
