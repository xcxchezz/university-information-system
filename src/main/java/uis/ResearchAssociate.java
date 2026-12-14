package uis;

import java.time.LocalDate;
import java.util.List;

public class ResearchAssociate extends Employee {
    final String fieldOfStudy;
    final List<Institute> institutes = new java.util.ArrayList<>();

    public ResearchAssociate(int ssNo, String name, String email, String fieldOfStudy, Institute institute) {
        super(ssNo, name, email);
        institutes.add(institute);
        this.fieldOfStudy = fieldOfStudy;
    }

    public void join(Institute institute) {
        if (institutes.contains(institute)) throw new IllegalArgumentException("Сотрудник уже на кафедре");
        institutes.add(institute);
    }
}
