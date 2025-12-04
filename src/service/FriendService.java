package service;

import model.Friend;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Сервіс для завантаження списку друзів із файлу friends.txt.
 * Клас є утилітним і не передбачає створення екземплярів.
 */
public final class FriendService {

    /**
     * Приватний конструктор, що забороняє створення екземплярів класу.
     */
    private FriendService() {}

    /**
     * Зчитує список друзів із resources/friends.txt.
     * Формат рядка:
     * Прізвище;Ім'я;YYYY-MM-DD;gender;email
     *
     * @return список друзів
     */
    public static List<Friend> loadFriends() {
        List<Friend> friends = new ArrayList<>();

        try {
            for (String line : FileService.readLines("friends.txt")) {
                String[] p = line.split(";");

                String surname = p[0].trim();
                String name = p[1].trim();
                LocalDate birthday = LocalDate.parse(p[2].trim());
                String gender = p[3].trim();
                String email = p[4].trim();

                friends.add(new Friend(surname, name, birthday, gender, email));
            }
        } catch (Exception e) {
            System.out.println("Помилка читання friends.txt: " + e.getMessage());
        }

        return friends;
    }
}
