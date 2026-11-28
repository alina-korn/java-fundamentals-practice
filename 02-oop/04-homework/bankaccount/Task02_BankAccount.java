package bankaccount;

/**
 Создайте класс BankAccount, который будет представлять банковский счет.
 Класс должен содержать:

 Поля:
 - Номер счета (accountNumber).
 - Баланс (balance).

 Методы:
 - deposit(double amount): пополнение счета.
 - withdraw(double amount): снятие денег с проверкой на достаточность средств.
 - getBalance(): возвращает текущий баланс.
 **/


public class Task02_BankAccount {

    public static void main(String[] args) {

        // Создаём счёт с нулевым балансом
        BankAccount account = new BankAccount("12345");

        System.out.println("Номер счёта: " + account.getAccountNumber());
        System.out.println("Начальный баланс: " + account.getBalance());

        // Пополняем счёт
        account.deposit(100);
        account.deposit(50);

        System.out.println("Баланс после пополнения: "
                + account.getBalance());

        // Снимаем 30
        boolean success = account.withdraw(30);

        if (success) {
            System.out.println("Успешно снято 30");
        } else {
            System.out.println("Недостаточно средств!");
        }

        // Пытаемся снять больше, чем есть
        boolean failed = account.withdraw(500);

        if (failed) {
            System.out.println("Успешно снято 500");
        } else {
            System.out.println("Недостаточно средств!");
        }

        // Выводим итоговый баланс
        System.out.printf("Итоговый баланс: %.2f%n",
                account.getBalance());
    }
}
