package model;

import java.time.LocalDate;

/**
 * Клас-модель, що описує друга у базі контактів додатку
 * «Random Gift Suggestions».
 *
 * <p>Об’єкт {@code Friend} містить основні дані про людину:
 * прізвище, ім’я, дату народження, стать та email. Ця інформація
 * використовується під час визначення подій, персоналізації тексту
 * привітання, добору подарунків та формування фінальної листівки.</p>
 *
 * <p>Клас є незмінним (immutable): усі поля оголошені як
 * {@code final}, а їх значення встановлюються лише один раз
 * через конструктор.</p>
 */
public class Friend {

    /** Прізвище друга. */
    private final String surname;

    /** Ім’я друга. */
    private final String name;

    /** Дата народження у форматі {@link LocalDate}. */
    private final LocalDate birthday;

    /**
     * Стать друга.
     * <p>Має містити одне з допустимих значень:
     * <ul>
     *   <li>{@code "male"}</li>
     *   <li>{@code "female"}</li>
     * </ul>
     */
    private final String gender;

    /** Контактний email друга. */
    private final String email;

    /**
     * Створює нового друга з указаними параметрами.
     *
     * @param surname  прізвище друга
     * @param name     ім’я друга
     * @param birthday дата народження (не може бути {@code null})
     * @param gender   стать друга ("male" або "female")
     * @param email    email, який використовується для контакту або ідентифікації
     */
    public Friend(String surname,
                  String name,
                  LocalDate birthday,
                  String gender,
                  String email) {

        this.surname = surname;
        this.name = name;
        this.birthday = birthday;
        this.gender = gender;
        this.email = email;
    }

    /**
     * Повертає повне ім’я друга у зручному форматі «Прізвище Ім’я».
     *
     * @return рядок із повним ім’ям
     */
    public String getFullName() {
        return surname + " " + name;
    }

    /**
     * Повертає ім’я друга.
     *
     * @return ім’я
     */
    public String getName() {
        return name;
    }

    /**
     * Повертає дату народження друга.
     *
     * @return дата народження у форматі {@link LocalDate}
     */
    public LocalDate getBirthday() {
        return birthday;
    }

    /**
     * Повертає стать друга.
     *
     * @return рядок "male" або "female"
     */
    public String getGender() {
        return gender;
    }

    /**
     * Повертає контактний email друга.
     *
     * @return email у вигляді рядка
     */
    public String getEmail() {
        return email;
    }

    /**
     * Повертає текстове представлення об’єкта {@code Friend}
     * у форматі:
     *
     * <pre>
     * Friend{surname='...', name='...', birthday=..., gender='...', email='...'}
     * </pre>
     *
     * <p>Використовується для тестування, журналювання та відлагодження.</p>
     *
     * @return текстовий опис друга
     */
    @Override
    public String toString() {
        return "Friend{" +
                "surname='" + surname + '\'' +
                ", name='" + name + '\'' +
                ", birthday=" + birthday +
                ", gender='" + gender + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
