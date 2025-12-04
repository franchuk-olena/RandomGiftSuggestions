package service;

import model.Friend;

import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Сервіс для генерації персоналізованих привітань на основі текстових
 * шаблонів, що зберігаються у директорії {@code resources/}.
 *
 * <p>Файли-шаблони містять заздалегідь підготовлені фрази та плейсхолдери,
 * які під час генерації замінюються персональними даними друга:</p>
 *
 * <ul>
 *     <li>{@code {{name}}} — ім’я отримувача;</li>
 *     <li>{@code {{gift}}} — випадково обраний подарунок відповідно до статі.</li>
 * </ul>
 *
 * <p>Приклад шаблону (template_birthday.txt):</p>
 * <pre>
 * Дорогий(а) {{name}}!
 * Вітаю тебе з Днем народження!
 * Нехай цей день буде наповнений радістю та світлом.
 * Твій подарунок сьогодні: {{gift}}.
 * </pre>
 *
 * <p>Сервіс повертає згенерований текст, готовий для відображення
 * у вітальній листівці або запису у файл.</p>
 */
public final class GreetingService {

    /** Приватний конструктор забороняє створення екземплярів утилітного класу. */
    private GreetingService() {}

    /**
     * Формує персоналізований текст привітання для конкретного друга.
     *
     * <p>Метод виконує такі кроки:</p>
     * <ol>
     *     <li>визначає назву файлу шаблону за типом свята;</li>
     *     <li>зчитує шаблон з директорії {@code resources/};</li>
     *     <li>замінює плейсхолдери на відповідні значення;</li>
     *     <li>повертає готовий текст привітання.</li>
     * </ol>
     *
     * <p>У разі помилки (відсутній файл, некоректна кодування тощо)
     * повертається службове повідомлення.</p>
     *
     * @param friend друг, якого вітаємо
     * @param reason тип свята (наприклад, "Birthday", "New Year", "Women Day")
     * @return фінальний текст привітання
     */
    public static String generateGreeting(Friend friend, String reason) {
        String templateFile = getTemplateFile(reason);

        try {
            String template = Files.readString(Path.of("resources", templateFile));

            template = template.replace("{{name}}", friend.getName());
            template = template.replace("{{gift}}", GiftService.getRandomGift(friend.getGender()));

            return template;

        } catch (Exception e) {
            return "Помилка формування привітання.";
        }
    }

    /**
     * Повертає назву файлу шаблону для вказаного типу свята.
     *
     * <p>Для кожного свята існує окремий файл у директорії {@code resources/}:</p>
     *
     * <ul>
     *   <li>{@code template_new_year.txt}</li>
     *   <li>{@code template_christmas.txt}</li>
     *   <li>{@code template_women_day.txt}</li>
     *   <li>{@code template_valentine.txt}</li>
     *   <li>{@code template_birthday.txt} (за замовчуванням)</li>
     * </ul>
     *
     * @param reason назва свята
     * @return ім’я файлу шаблону
     */
    private static String getTemplateFile(String reason) {
        return switch (reason) {
            case "New Year" -> "template_new_year.txt";
            case "Christmas" -> "template_christmas.txt";
            case "Women Day" -> "template_women_day.txt";
            case "Valentine Day" -> "template_valentine.txt";
            default -> "template_birthday.txt";
        };
    }
}
