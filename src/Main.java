import model.Friend;
import service.FriendService;
import service.GreetingService;
import service.HolidayService;
import ui.GreetingWindowSwing;

import java.time.LocalDate;
import java.util.List;

/**
 * Головний клас застосунку.
 *
 * Цей клас виконує такі функції:
 * <ul>
 *     <li>завантажує список друзів з файлу;</li>
 *     <li>перевіряє, чи потрібно когось привітати сьогодні;</li>
 *     <li>генерує текст привітання;</li>
 *     <li>відкриває графічне вікно листівки (Swing);</li>
 *     <li>підбирає кольори, зображення та оформлення відповідно до свята.</li>
 * </ul>
 */
public class Main {

    /**
     * Точка входу у програму.
     *
     * @param args параметри командного рядка (не використовуються)
     */
    public static void main(String[] args) {

        // Завантаження списку друзів
        List<Friend> friends = FriendService.loadFriends();
        LocalDate today = LocalDate.now();

        // Визначення свята (якщо сьогодні є)
        String holidayToday = HolidayService.getHolidayToday();

        boolean hasGreetings = false;

        // Перевіряємо кожного друга
        for (Friend f : friends) {

            boolean isBirthday =
                    f.getBirthday().getDayOfMonth() == today.getDayOfMonth()
                            && f.getBirthday().getMonthValue() == today.getMonthValue();

            boolean isWomenDay =
                    holidayToday != null
                            && holidayToday.equals("Women Day")
                            && f.getGender().equalsIgnoreCase("female");

            boolean isOtherHoliday =
                    holidayToday != null
                            && !holidayToday.equals("Women Day");

            // Умови привітання
            if (isBirthday || isWomenDay || isOtherHoliday) {

                // Чоловіків 8 березня не вітаємо
                if ("Women Day".equals(holidayToday)
                        && f.getGender().equalsIgnoreCase("male")) {
                    continue;
                }

                hasGreetings = true;

                String reason = isBirthday ? "Birthday" : holidayToday;

                String greeting = GreetingService.generateGreeting(f, reason);

                // Відкриття вікна листівки
                GreetingWindowSwing.show(
                        f.getFullName(),
                        reason,
                        greeting,
                        f.getGender()
                );
            }
        }

        // Якщо сьогодні нікого не вітаємо
        if (!hasGreetings) {
            System.out.println("Сьогодні немає свят або нікого не потрібно вітати.");
        }
    }
}
