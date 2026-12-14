package uis;

import java.time.LocalDate;
import java.util.List;

public class Faculty {
    final String name;
    final Employee dean;
    final List<Institute> institutes = new java.util.ArrayList<>();

    public Faculty(String name, Employee dean) {
        this.name = name;
        this.dean = dean;
    }

}
