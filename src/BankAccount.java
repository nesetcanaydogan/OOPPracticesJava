public class BankAccount {
    private String owner;
    private double balance;

    // Constructor
    public BankAccount(String owner, double initialBalance) {
        this.owner = owner;
        if (initialBalance >= 0) {
            this.balance = initialBalance;
        } else this.balance = 0;
    }

    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    public void setOwner(String owner) {
        if (owner != null && !owner.isEmpty()) {
            this.owner = owner;
        } else System.out.println("Geçersiz isim!");
    }

    public void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
            System.out.println("Yatırılan Para: " + amount);
        } else System.out.println("Başarısız işlem!");
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Geçersiz miktar");
            return false;
        }
        if (amount > this.balance) {
            System.out.println("Yetersiz bakiye!");
            return false;
        }
        this.balance -= amount;
        System.out.println(amount + " TL çekildi");
        return true;
    }

    public void displayAccount() {
        System.out.println("Sahip: " + this.owner + ", Bakiye: " + this.balance);
    }
}
