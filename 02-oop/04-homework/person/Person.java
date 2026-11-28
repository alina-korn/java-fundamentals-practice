
package person;

import java.util.Objects;

public class Person {

    private String name;
    private int age;
    private String gender;
    private String city;

    // Конструктор только с именем
    public Person(String name) {
        this(name, 0, "неизвестно", "неизвестно");
    }

    // Конструктор с именем и возрастом
    public Person(String name, int age) {
        this(name, age, "неизвестно", "неизвестно");
    }

    // Конструктор со всеми полями
    public Person(String name, int age, String gender, String city) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.city = city;
    }

    // Геттеры и сеттеры

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    // Сравнение людей по имени и возрасту

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        Person person = (Person) o;

        return age == person.age
                && Objects.equals(name, person.name);
    }

    // Хеш-код по имени и возрасту

    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }

    // Удобный вывод информации о человеке

    @Override
    public String toString() {
        return String.format(
                "Person{имя='%s', возраст=%d, пол='%s', город='%s'}",
                name, age, gender, city
        );
    }
}
