package service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * Утилітний сервіс для роботи з текстовими файлами у програмі
 * «Random Gift Suggestions».
 *
 * <p>Клас містить статичні методи для:
 * <ul>
 *   <li>читання файлів із директорії {@code resources/};</li>
 *   <li>запису текстових результатів у файли формату {@code output_*.txt};</li>
 * </ul>
 *
 * <p>Сервіс є статичним і не може бути створений як об’єкт
 * (конструктор приватний). Це відповідає шаблону
 * «utility class» згідно Java Style Guide.</p>
 */
public final class FileService {

    /**
     * Приватний конструктор забороняє створення екземплярів утилітного класу.
     */
    private FileService() {}

    /**
     * Зчитує всі рядки текстового файлу, який знаходиться в директорії
     * {@code resources/}.
     *
     * <p>Файл повинен існувати і бути доступним. У противному разі
     * буде згенеровано {@link IOException}.</p>
     *
     * @param fileName ім’я файлу (наприклад, {@code "friends.txt"})
     * @return список рядків тексту з файлу
     * @throws IOException якщо файл не існує або недоступний
     */
    public static List<String> readLines(String fileName) throws IOException {
        Path path = Path.of("resources", fileName);
        return Files.readAllLines(path);
    }

    /**
     * Записує текст у файл формату {@code output_*.txt}.
     *
     * <p>Якщо файл відсутній, він буде створений автоматично.
     * У разі помилки запису виводиться службове повідомлення,
     * але виключення не передається далі — це зроблено для
     * зручності використання логіки запису.</p>
     *
     * @param fileName ім’я файлу без префіксу (наприклад, {@code "greeting.txt"})
     * @param text     текст, який потрібно записати у файл
     */
    public static void writeFile(String fileName, String text) {
        try {
            Path outputPath = Path.of("output_" + fileName);
            Files.writeString(outputPath, text);
        } catch (IOException e) {
            System.out.println("Помилка запису у файл: " + fileName);
        }
    }
}
