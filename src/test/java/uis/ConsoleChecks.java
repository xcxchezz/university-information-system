package uis;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

/** Проверяет сценарии UC1–UC4 через те же команды, что вводит оператор. */
public final class ConsoleChecks {
    private static String run(String... commands) {
        var previousInput = System.in;
        var previousOutput = System.out;
        var bytes = new ByteArrayOutputStream();
        try (var capture = new PrintStream(bytes, true, StandardCharsets.UTF_8)) {
            String input = String.join("\n", commands) + "\n";
            System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
            System.setOut(capture);
            Main.main(new String[0]);
        } finally {
            System.setIn(previousInput);
            System.setOut(previousOutput);
        }
        return bytes.toString(StandardCharsets.UTF_8);
    }

    private static void contains(String output, String expected) {
        if (!output.contains(expected)) throw new AssertionError("Нет строки «" + expected + "»");
    }

    public static void main(String[] args) {
        String log = run("2", "3", "Атлас", "12", "3", "1", "102", "4", "3", "ПИ",
                "2", "3", "Атлас", "23", "3", "1", "102", "4", "3", "ПИ", "1", "0");
        contains(log, "Участие уже зарегистрировано");
        contains(log, "Курс уже назначен");
        contains(log, "Сотрудник уже на кафедре");
        String summary = log.substring(log.lastIndexOf("ФКН | декан"));
        contains(summary, "Сотрудников — 4");
        contains(summary, "Олег Волков — 12 ч");
        contains(summary, "Анна Орлова / ИИ / Статистика / UML");
        contains(summary, "Олег Волков / ИИ / ПИ");
        if (summary.contains("23 ч")) throw new AssertionError("Повторная запись изменила часы");

        String errors = run("9", "4", "abc", "4", "4", "ПИ", "4", "3", "Нет", "1", "0");
        contains(errors, "Нет такого пункта");
        contains(errors, "Введите целое число");
        contains(errors, "Научный сотрудник не найден");
        contains(errors, "Кафедра не найдена");
        if (errors.contains("Олег Волков / ИИ / ПИ")) throw new AssertionError("Лишняя кафедра");
        System.out.println("OK — UC1–UC4, повторные операции и ошибки ввода");
    }
}
