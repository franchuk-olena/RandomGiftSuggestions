import model.Friend;
import service.FriendService;
import service.GreetingService;
import service.HolidayService;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

/**
 * Тестовий клас для демонстрації роботи застосунку у двох режимах:
 * <ul>
 *     <li><b>Ручне введення</b> даних користувачем у консоль;</li>
 *     <li><b>Автоматичне завантаження</b> списку друзів із файлу
 *         {@code friends.txt} через {@link FriendService}.</li>
 * </ul>
 *
 * <p>Цей клас не відкриває графічне вікно листівки (на відміну від {@link Main}),
 * а лише виводить згенероване текстове привітання у консоль — для швидкого
 * тестування правильності логіки формування поздоровлення.</p>
 */
public class TestRunner {

    /**
     * Точка входу в тестовий модуль.
     *
     * <p>У режимі 1 користувач вводить усі дані друга вручну, після чого
     * програма перевіряє, чи є сьогодні день народження або свято,
     * і генерує відповідне текстове привітання.</p>
     *
     * <p>У режимі 2 програма лише перевіряє, чи правильно зчитано
     * список друзів із файла.</p>
     *
     * @param args аргументи командного рядка (не використовуються)
     */
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Оберіть режим:");
        System.out.println("1 — ручне введення");
        System.out.println("2 — читання friends.txt");
        System.out.print("Ваш вибір: ");

        int mode = sc.nextInt();
        sc.nextLine(); // очищення буфера

        // ===============================================================
        // 1. РЕЖИМ РУЧНОГО ВВЕДЕННЯ
        // ===============================================================
        if (mode == 1) {

            System.out.print("Введіть ім'я: ");
            String name = sc.nextLine();

            System.out.print("Введіть прізвище: ");
            String surname = sc.nextLine();

            System.out.print("Дата народження (YYYY-MM-DD): ");
            LocalDate birthday = LocalDate.parse(sc.nextLine());

            System.out.print("Стать (male/female): ");
            String gender = sc.nextLine().trim();

            System.out.print("Email: ");
            String email = sc.nextLine();

            // Створення об’єкта друга
            Friend f = new Friend(surname, name, birthday, gender, email);

            // Перевірка дня народження
            LocalDate today = LocalDate.now();
            boolean isBirthday =
                    birthday.getDayOfMonth() == today.getDayOfMonth()
                            && birthday.getMonthValue() == today.getMonthValue();

            // Сьогоднішнє свято, якщо є
            String holiday = HolidayService.getHolidayToday();

            // Визначення причини привітання
            String reason = isBirthday ? "Birthday" : holiday;

            // Генерація тексту
            String greeting = GreetingService.generateGreeting(f, reason);

            // Вивід результату
            System.out.println("\n────────────────────────────────────────");
            System.out.println("🎉 ЗГЕНЕРОВАНЕ ПРИВІТАННЯ:");
            System.out.println("────────────────────────────────────────\n");
            System.out.println(greeting);
            System.out.println();

        }

        // ===============================================================
        // 2. РЕЖИМ ЧИТАННЯ З ФАЙЛУ
        // ===============================================================
        else if (mode == 2) {

            List<Friend> list = FriendService.loadFriends();
            System.out.println("Завантажено друзів: " + list.size());
        }

        // ===============================================================
        // 3. НЕКОРЕКТНИЙ ВВІД
        // ===============================================================
        else {
            System.out.println("❌ Невірний вибір. Спробуйте знову.");
        }
    }
}
