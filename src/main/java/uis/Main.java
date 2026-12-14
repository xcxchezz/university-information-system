package uis;

import java.util.Scanner;

public class Main {
    private static String ask(Scanner input, String label) {
        System.out.print(label + " > ");
        return input.nextLine().strip();
    }

    public static void main(String[] args) {
        University u = University.demo();
        Scanner input = new Scanner(System.in);
        u.show();
        while (true) {
            System.out.println("1 Сводка | 2 Участие в проекте | 3 Назначить курс | 4 Прикрепить к кафедре | 0 Выход");
            if (!input.hasNextLine()) return;
            String choice = input.nextLine().strip();
            if (choice.equals("0")) return;
            if (choice.equals("1")) { u.show(); continue; }
            try {
                if (!choice.matches("[234]")) throw new IllegalArgumentException("Нет такого пункта");
                int id = Integer.parseInt(ask(input, "Код сотрудника"));
                switch (choice) {
                    case "2" -> u.registerParticipation(id, ask(input, "Проект"), Integer.parseInt(ask(input, "Часы")));
                    case "3" -> u.assignCourse(id, Integer.parseInt(ask(input, "ID курса")));
                    case "4" -> u.attach(id, ask(input, "Кафедра"));
                }
                System.out.println("Готово");
            } catch (NumberFormatException ex) {
                System.out.println("Введите целое число");
            } catch (IllegalArgumentException ex) {
                System.out.println(ex.getMessage());
            } catch (java.util.NoSuchElementException ex) {
                return;
            }
        }
    }
}
