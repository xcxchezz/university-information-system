package uis;

import java.time.LocalDate;
import java.util.List;

public abstract class Employee {
    final int ssNo;
    final String name;
    final String email;

    public Employee(int ssNo, String name, String email) {
        this.ssNo = ssNo;
        this.name = name;
        this.email = email;
    }

}
