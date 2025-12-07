import java.math.BigDecimal;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class ConcurrentBank {

    private final Map<Integer, BankAccount> accounts = new ConcurrentHashMap<>();
    private AtomicInteger idGen = new AtomicInteger(1);

    public ConcurrentBank() {

    }

    public BankAccount createAccount(int initialBalance) {
        int id = idGen.getAndIncrement();
        BankAccount bankAccount = new BankAccount(id, BigDecimal.valueOf(initialBalance));
        accounts.put(id, bankAccount);
        return bankAccount;
    }

    public void transfer(BankAccount from, BankAccount to, int amount) {
        if (from.getBalance().compareTo(BigDecimal.valueOf(amount)) < 0) {
            throw new IllegalArgumentException("Недостаточно средств на счету");
        }

        BankAccount first = from.getId() < to.getId() ? from :to;
        BankAccount second = from.getId() < to.getId() ? to :from;

        synchronized (first){
            synchronized (second){
                from.withdraw(BigDecimal.valueOf(amount));
                to.deposit(BigDecimal.valueOf(amount));
            }
        }

        System.out.println("Транзакция выполнена");
    }

    public BigDecimal getTotalBalance(){
        Collection<BankAccount> values = accounts.values();
        return values.stream()
                .map(x -> x.getBalance())
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }


}
