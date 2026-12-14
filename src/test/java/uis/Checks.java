package uis;

public class Checks {
    static void reject(Runnable operation) {
        try { operation.run(); }
        catch (IllegalArgumentException expected) { return; }
        throw new AssertionError("Ожидался отказ");
    }
    public static void main(String[] args) {
        University u = University.demo();
        reject(() -> u.registerParticipation(3, "Атлас", 0));
        reject(() -> u.registerParticipation(4, "Атлас", 1));
        reject(() -> u.registerParticipation(3, "Нет", 8));
        u.registerParticipation(3, "Атлас", 8);
        reject(() -> u.registerParticipation(3, "Атлас", 6));
        reject(() -> u.assignCourse(3, 102));
        reject(() -> u.assignCourse(1, 999));
        u.assignCourse(1, 102);
        reject(() -> u.assignCourse(1, 102));
        u.attach(3, "ПИ");
        reject(() -> u.attach(3, "ПИ"));
        if (u.projects.getFirst().participants.size() != 2 ||
            u.projects.getFirst().participants.getLast().hours != 8 ||
            ((Lecturer)u.employees.getFirst()).courses.size() != 2 ||
            ((ResearchAssociate)u.employees.get(2)).institutes.size() != 2)
            throw new AssertionError();
        System.out.println("OK — 3 успешные операции и 8 ожидаемых отказов");
    }
}
