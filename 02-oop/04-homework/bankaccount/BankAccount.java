
package bankaccount;

public class BankAccount {

    private final String accountNumber;
    private double balance;

    // Создание счёта с нулевым балансом
    public BankAccount(String accountNumber) {
        this.accountNumber = accountNumber;
        this.balance = 0.0;
    }

    // Пополнение счёта
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Сумма пополнения должна быть больше нуля."
            );
        }

        balance += amount;
    }

    // Снятие денег
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Сумма снятия должна быть больше нуля."
            );
        }

        if (amount > balance) {
            return false;
        }

        balance -= amount;
        return true;
    }

    // Получение номера счёта
    public String getAccountNumber() {
        return accountNumber;
    }

    // Получение текущего баланса
    public double getBalance() {
        return balance;
    }
}