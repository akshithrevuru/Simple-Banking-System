
package app;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Account {
    private final String holderName;
    private BigDecimal balance;
    private final Transaction[] recent = new Transaction[5];
    private int writeIndex = 0;
    private int count = 0;

    public Account(String holderName, BigDecimal openingBalance) {
        if (holderName == null || holderName.trim().isEmpty())
            throw new IllegalArgumentException("Account holder name required.");
        if (openingBalance.compareTo(BigDecimal.ZERO) < 0)
            throw new IllegalArgumentException("Opening balance cannot be negative.");
        this.holderName = holderName.trim();
        this.balance = openingBalance.setScale(2, RoundingMode.HALF_UP);
    }

    public String getHolderName() { return holderName; }
    public BigDecimal getBalance() { return balance.setScale(2, RoundingMode.HALF_UP); }

    public void deposit(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0)
            throw new IllegalArgumentException("Deposit must be positive.");
        balance = balance.add(amount);
        record(new Transaction(Transaction.Type.DEPOSIT, amount));
    }

    public void withdraw(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0)
            throw new IllegalArgumentException("Withdrawal must be positive.");
        if (amount.compareTo(balance) > 0)
            throw new IllegalArgumentException("Insufficient funds.");
        balance = balance.subtract(amount);
        record(new Transaction(Transaction.Type.WITHDRAW, amount));
    }

    public Transaction[] getRecentTransactions() {
        Transaction[] out = new Transaction[count];
        for (int i = 0; i < count; i++) {
            int idx = (writeIndex - 1 - i + recent.length) % recent.length;
            out[i] = recent[idx];
        }
        return out;
    }

    private void record(Transaction t) {
        recent[writeIndex] = t;
        writeIndex = (writeIndex + 1) % recent.length;
        if (count < recent.length) count++;
    }

    @Override
    public String toString() {
        return "Account{ holder='" + holderName + "', balance=" + balance + " }";
    }
}
