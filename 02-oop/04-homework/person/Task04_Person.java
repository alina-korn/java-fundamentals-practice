package person;

/**
 Создайте класс Person, который будет представлять человека. Класс должен содержать:

 Поля:
 - Имя (name) — строка.
 - Возраст (age) — целое число.
 - Пол (gender) — строка (например, "мужчина" или "женщина").
 - Город (city) — строка.

 Несколько конструкторов:
 - Конструктор, принимающий только имя.
 - Конструктор, принимающий имя и возраст.
 - Конструктор, принимающий все поля.

 Методы:
 - Геттеры и сеттеры для всех полей.
 - Переопределите методы equals и hashCode так, чтобы люди считались равными, если у них совпадают имя и возраст.

 */
public class Task04_Person {

    public static void main(String[] args) {

        // 1. Проверяем конструкторы
        System.out.println("--- Проверяем конструкторы ---");

        Person p1 = new Person("Анна");
        Person p2 = new Person("Иван", 25);
        Person p3 = new Person("Мария", 30, "женщина", "Москва");

        System.out.println("p1: " + p1);
        System.out.println("p2: " + p2);
        System.out.println("p3: " + p3);

        // 2. Проверяем геттеры и сеттеры
        System.out.println("\n--- Проверяем геттеры и сеттеры ---");

        System.out.println("Имя до изменения: " + p1.getName());
        System.out.println("Возраст до изменения: " + p1.getAge());

        // Изменяем поля существующего объекта
        p1.setName("Анна Иванова");
        p1.setAge(25);
        p1.setGender("женщина");
        p1.setCity("Казань");

        // Получаем обновлённые значения
        System.out.println("Имя: " + p1.getName());
        System.out.println("Возраст: " + p1.getAge());
        System.out.println("Пол: " + p1.getGender());
        System.out.println("Город: " + p1.getCity());

        System.out.println("p1 после изменений: " + p1);

        // 3. Проверяем equals()
        System.out.println("\n--- Проверяем equals ---");

        // То же имя и возраст, но другой город
        Person p4 = new Person(
                "Мария", 30, "женщина", "Санкт-Петербург"
        );

        // То же имя и возраст, но другой конструктор
        Person p5 = new Person("Мария", 30);

        System.out.println("p3 и p4 равны? " + p3.equals(p4));
        System.out.println("p3 и p5 равны? " + p3.equals(p5));
        System.out.println("p1 и p3 равны? " + p1.equals(p3));

        // 4. Проверяем hashCode()
        System.out.println("\n--- Проверяем hashCode ---");

        System.out.println("hashCode p3: " + p3.hashCode());
        System.out.println("hashCode p4: " + p4.hashCode());
        System.out.println("hashCode p5: " + p5.hashCode());

        System.out.println(
                "Хеш-коды p3 и p4 равны? "
                        + (p3.hashCode() == p4.hashCode())
        );
    }
}