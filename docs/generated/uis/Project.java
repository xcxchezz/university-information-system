package uis;

import java.time.LocalDate;
import java.util.List;

public class Project {
    private String name;
    private LocalDate start;
    private LocalDate end;
    private List<Participation> participants;
    public void add(ResearchAssociate researcher, int hours) {
        throw new UnsupportedOperationException();
    }
}
