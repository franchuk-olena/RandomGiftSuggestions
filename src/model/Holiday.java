package model;

/**
 * Модель об’єкта «Свято» у системі нагадувань.
 *
 * <p>Клас описує свято, яке має фіксовану дату — день та місяць.
 * Рік не зберігається, оскільки подія повторюється щороку. Такий
 * підхід підходить для фіксованих щорічних свят, як-от:</p>
 *
 * <ul>
 *     <li>New Year (1 січня)</li>
 *     <li>Christmas (25 грудня або 7 січня)</li>
 *     <li>Women Day (8 березня)</li>
 *     <li>Valentine Day (14 лютого)</li>
 * </ul>
 *
 * <p>Об’єкти цього класу використовуються у
 * {@link service.HolidayService} для визначення, чи збігається
 * сьогоднішня дата з якимось із відомих свят.</p>
 *
 * <p>Клас є повністю незмінним (immutable): усі поля оголошені як
 * {@code final}, їх значення задаються один раз у конструкторі
 * та не можуть бути змінені надалі.</p>
 */
public class Holiday {

    /** Назва свята (наприклад, "Christmas", "Women Day"). */
    private final String name;

    /** Номер місяця свята у діапазоні 1–12. */
    private final int month;

    /** День місяця, на який припадає свято. */
    private final int day;

    /**
     * Створює новий екземпляр свята з указанням назви, місяця та дня.
     *
     * @param name  назва свята
     * @param month номер місяця (1–12)
     * @param day   день місяця (1–31)
     * @throws IllegalArgumentException якщо значення дати виходять за межі допустимого
     */
    public Holiday(String name, int month, int day) {
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException("Місяць повинен бути в діапазоні 1–12.");
        }
        if (day < 1 || day > 31) {
            throw new IllegalArgumentException("День повинен бути в діапазоні 1–31.");
        }

        this.name = name;
        this.month = month;
        this.day = day;
    }

    /**
     * Повертає назву свята.
     *
     * @return рядок із назвою свята
     */
    public String getName() {
        return name;
    }

    /**
     * Повертає номер місяця, на який припадає свято.
     *
     * @return значення від 1 до 12
     */
    public int getMonth() {
        return month;
    }

    /**
     * Повертає день місяця, на який припадає свято.
     *
     * @return значення від 1 до 31
     */
    public int getDay() {
        return day;
    }

    /**
     * Повертає текстове представлення свята у форматі:
     * <pre>
     * Name (day.month)
     * </pre>
     *
     * @return зручний текстовий опис свята
     */
    @Override
    public String toString() {
        return name + " (" + day + "." + month + ")";
    }
}
