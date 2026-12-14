package uis;

import java.time.LocalDate;
import java.util.List;

public class University {
    final List<Faculty> faculties = new java.util.ArrayList<>();
    final List<Employee> employees = new java.util.ArrayList<>();
    final List<Project> projects = new java.util.ArrayList<>();
    final List<Course> courses = new java.util.ArrayList<>();
    private ResearchAssociate researcher(int id) {
        for (Employee employee : employees)
            if (employee.ssNo == id && employee instanceof ResearchAssociate scientist) return scientist;
        throw new IllegalArgumentException("Научный сотрудник не найден");
    }

    public void registerParticipation(int employeeId, String projectName, int hours) {
        ResearchAssociate scientist = researcher(employeeId);
        Project project = projects.stream().filter(p -> p.name.equalsIgnoreCase(projectName))
                .findFirst().orElseThrow(() -> new IllegalArgumentException("Проект не найден"));
        project.add(scientist, hours);
    }

    public void assignCourse(int employeeId, int courseId) {
        if (!(researcher(employeeId) instanceof Lecturer lecturer))
            throw new IllegalArgumentException("Сотрудник не преподаёт");
        Course course = courses.stream().filter(c -> c.id == courseId).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Курс не найден"));
        lecturer.teach(course);
    }

    public void attach(int employeeId, String institute) {
        ResearchAssociate scientist = researcher(employeeId);
        Institute department = faculties.stream().flatMap(f -> f.institutes.stream())
                .filter(i -> i.name.equalsIgnoreCase(institute)).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Кафедра не найдена"));
        scientist.join(department);
    }

    public void show() {
        for (Faculty f : faculties) {
            System.out.println(f.name + " | декан " + f.dean.name);
            for (Institute i : f.institutes) System.out.println("  " + i.name + " — " + i.address);
        }
        System.out.println("Сотрудников — " + employees.size());
        for (Employee e : employees) {
            System.out.print(e.ssNo + " " + e.name);
            if (e instanceof ResearchAssociate r)
                r.institutes.forEach(i -> System.out.print(" / " + i.name));
            if (e instanceof Lecturer l)
                l.courses.forEach(c -> System.out.print(" / " + c.name));
            System.out.println();
        }
        for (Course c : courses) System.out.println(c.id + " " + c.name + " (" + c.weeklyDuration + " ч/нед.)");
        for (Project p : projects) {
            System.out.println("Проект «" + p.name + "» " + p.start + " — " + p.end);
            for (Participation item : p.participants)
                System.out.println("  " + item.researcher.name + " — " + item.hours + " ч");
        }
    }

    public static University demo() {
        University u = new University();
        Institute ai = new Institute("ИИ", "Корпус 1");
        Institute se = new Institute("ПИ", "Корпус 2");
        Lecturer a = new Lecturer(1, "Анна Орлова", "a@example.org", "Анализ данных", ai);
        Lecturer b = new Lecturer(2, "Иван Миронов", "b@example.org", "Моделирование", se);
        u.employees.addAll(List.of(a, b, new ResearchAssociate(3, "Олег Волков", "c@example.org", "ML", ai),
                new AdministrativeEmployee(4, "Елена Лукина", "d@example.org")));
        Faculty faculty = new Faculty("ФКН", a);
        faculty.institutes.addAll(List.of(ai, se));
        u.faculties.add(faculty);
        u.courses.addAll(List.of(new Course(101, "Статистика", 4), new Course(102, "UML", 2)));
        u.assignCourse(1, 101);
        u.assignCourse(2, 102);
        u.projects.add(new Project("Атлас", LocalDate.of(2026, 9, 1), LocalDate.of(2027, 5, 31)));
        u.registerParticipation(1, "Атлас", 16);
        return u;
    }
}
