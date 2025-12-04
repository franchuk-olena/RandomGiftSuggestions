package service;

import java.util.List;
import java.util.Random;

/**
 * Сервіс для вибору випадкового подарунка залежно від статі отримувача.
 *
 * <p>Логіка сервісу базується на використанні текстових файлів:
 * <ul>
 *     <li>{@code gifts_women.txt} — список подарунків для жінок;</li>
 *     <li>{@code gifts_men.txt} — список подарунків для чоловіків.</li>
 * </ul>
 *
 * <p>У кожному з цих файлів міститься один подарунок на рядок.
 * Сервіс випадковим чином обирає один із них.</p>
 *
 * <p>У разі помилки читання або якщо файл порожній —
 * повертається універсальний подарунок «Подарунок».</p>
 */
public final class GiftService {

    /** Генератор випадкових чисел для вибору подарунка. */
    private static final Random RANDOM = new Random();

    /** Приватний конструктор забороняє створення об’єктів утилітного класу. */
    private GiftService() {}

    /**
     * Повертає випадковий подарунок зі списку відповідної статі.
     *
     * <p>Якщо {@code gender="female"} → використовується файл
     * {@code gifts_women.txt}. В іншому випадку — {@code gifts_men.txt}.</p>
     *
     * <p>Файл повинен містити хоча б один рядок — один подарунок на рядок.</p>
     *
     * @param gender стать отримувача (“male” або “female”)
     * @return випадково обраний подарунок або резервний варіант «Подарунок»
     */
    public static String getRandomGift(String gender) {
        try {
            List<String> gifts;

            if ("female".equalsIgnoreCase(gender)) {
                gifts = FileService.readLines("gifts_women.txt");
            } else {
                gifts = FileService.readLines("gifts_men.txt");
            }

            if (gifts.isEmpty()) {
                return "Подарунок";
            }

            int index = RANDOM.nextInt(gifts.size());
            return gifts.get(index).trim();

        } catch (Exception e) {
            return "Подарунок";
        }
    }
}
