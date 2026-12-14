package uis;

import java.time.LocalDate;
import java.util.List;

public class Participation {
    final ResearchAssociate researcher;
    final int hours;

    public Participation(ResearchAssociate researcher, int hours) {
        if (hours <= 0) throw new IllegalArgumentException("Часы должны быть положительными");
        this.researcher = researcher;
        this.hours = hours;
    }

}
