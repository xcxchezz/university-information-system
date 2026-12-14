package uis;

import java.time.LocalDate;
import java.util.List;

public class Course {
    final int id;
    final String name;
    final double weeklyDuration;

    public Course(int id, String name, double weeklyDuration) {
        this.id = id;
        this.name = name;
        this.weeklyDuration = weeklyDuration;
    }

}
