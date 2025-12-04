package service;

import model.Holiday;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Сервіс для роботи зі святами.
 * Клас є утилітним і не передбачає створення об'єктів.
 */
public final class HolidayService {

    /**
     * Приватний конструктор, що блокує створення екземплярів.
     */
    private HolidayService() {}

    /**
     * Зчитує свята з файлу holidays.txt.
     *
     * @return список свят
     */
    public static List<Holiday> loadHolidays() {
        List<Holiday> list = new ArrayList<>();

        try {
            for (String line : FileService.readLines("holidays.txt")) {
                String[] p = line.split(";");
                LocalDate date = LocalDate.parse(p[0].trim());
                String name = p[1].trim();
                list.add(new Holiday(name, date.getMonthValue(), date.getDayOfMonth()));
            }
        } catch (Exception e) {
            System.out.println("Помилка читання holidays.txt");
        }

        return list;
    }

    /**
     * Визначає, чи припадає на сьогодні якесь свято.
     *
     * @return назву свята або null
     */
    public static String getHolidayToday() {
        LocalDate now = LocalDate.now();

        for (Holiday h : loadHolidays()) {
            if (h.getMonth() == now.getMonthValue() &&
                    h.getDay() == now.getDayOfMonth()) {
                return h.getName();
            }
        }
        return null;
    }
}
