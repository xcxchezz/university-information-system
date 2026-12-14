package uis;

import java.time.LocalDate;
import java.util.List;

public class Project {
    final String name;
    final LocalDate start;
    final LocalDate end;
    final List<Participation> participants = new java.util.ArrayList<>();

    public Project(String name, LocalDate start, LocalDate end) {
        if (end.isBefore(start)) throw new IllegalArgumentException("Ошибка дат");
        this.name = name;
        this.start = start;
        this.end = end;
    }

    public void add(ResearchAssociate researcher, int hours) {
        if (participants.stream().anyMatch(p -> p.researcher == researcher))
            throw new IllegalArgumentException("Участие уже зарегистрировано");
        participants.add(new Participation(researcher, hours));
    }
}
