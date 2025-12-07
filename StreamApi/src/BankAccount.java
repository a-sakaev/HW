import java.math.BigDecimal;

public class BankAccount {

    private final int id;
    private BigDecimal balance;
    private final Object lock = new Object();

    public BankAccount(int id, BigDecimal balance) {
        this.id = id;
        this.balance = balance;
    }

    public BigDecimal deposit(BigDecimal amount) {
        synchronized (lock) {
            return balance = balance.add(amount);
        }
    }

    public BigDecimal withdraw(BigDecimal amount) {
        synchronized (lock) {
            return balance = balance.subtract(amount);
        }
    }

    public BigDecimal getBalance() {
        synchronized (lock) {
            return balance;
        }
    }

    public int getId(){
        return id;
    }
}
