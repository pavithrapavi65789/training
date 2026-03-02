package module3;

public class bankaccount {
    int accountNumber;
    double balance;

    void deposit(double amount) {
        balance += amount;
    }

    void withdraw(double amount) {
        balance -= amount;
    }

    void display() {
        System.out.println("Balance: " + balance);
    }

    public static void main(String[] args) {
        bankaccount b = new bankaccount();
        b.accountNumber = 12345;
        b.deposit(1000);
        b.withdraw(200);
        b.display();
    }
}
