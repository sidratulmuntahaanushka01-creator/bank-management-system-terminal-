import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
public class BankService {

    private final BankData data = DataStore.load();
    public Account createAccount(String name, String phone, String email, String password,
                                 String type, BigDecimal opening) throws BankException {
        Account a = new Account();
        a.setId(++data.lastId);
        a.setName(name);
        a.setPhone(phone);
        a.setEmail(email);
        a.setPasswordHash(PasswordUtil.hash(password));
        a.setType(type);
        if (opening.signum() > 0) {
            a.setBalance(opening);
            record(a, "DEPOSIT", opening, "Opening deposit");
        }
        data.accounts.put(a.getId(), a);
        save();
        return a;
    }
    public Account findAccount(String accNo) {
        int id = Account.parseAccNo(accNo);
        return id < 0 ? null : data.accounts.get(id);
    }

    public boolean verifyPassword(Account acc, String password) {
        return PasswordUtil.hash(password).equals(acc.getPasswordHash());
    }

    public void deposit(Account acc, BigDecimal amount) throws BankException {
        acc.setBalance(acc.getBalance().add(amount));
        record(acc, "DEPOSIT", amount, "Cash deposit");
        save();
    }

    public void withdraw(Account acc, BigDecimal amount) throws BankException {
        checkCanSpend(acc, amount);
        acc.setBalance(acc.getBalance().subtract(amount));
        record(acc, "WITHDRAW", amount, "Cash withdrawal");
        save();
    }

    public void transfer(Account from, Account to, BigDecimal amount) throws BankException {
        if (from.getId() == to.getId()) {
            throw new BankException("You cannot transfer to your own account.");
        }
        checkCanSpend(from, amount);

        from.setBalance(from.getBalance().subtract(amount));
        to.setBalance(to.getBalance().add(amount));
        record(from, "TRANSFER OUT", amount, "To " + to.getAccNo() + " (" + to.getName() + ")");
        record(to, "TRANSFER IN", amount, "From " + from.getAccNo() + " (" + from.getName() + ")");
        save();
    }


    public List<Transaction> getHistory(Account acc) {
        return acc.getHistory();
    }
    public void updateProfile(Account acc) throws BankException {
        save();
    }

    public void changePassword(Account acc, String newPassword) throws BankException {
        acc.setPasswordHash(PasswordUtil.hash(newPassword));
        save();
    }

    public BigDecimal calculateInterest(Account acc) {
        return acc.getBalance().multiply(Account.SAVINGS_RATE)
                .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
    }

    public BigDecimal addInterest(Account acc) throws BankException {
        BigDecimal interest = calculateInterest(acc);
        if (interest.signum() <= 0) {
            throw new BankException("No interest to add.");
        }
        acc.setBalance(acc.getBalance().add(interest));
        record(acc, "INTEREST", interest, "Yearly interest");
        save();
        return interest;
    }
    public BigDecimal deleteAccount(Account acc) throws BankException {
        BigDecimal payout = acc.getBalance();
        data.accounts.remove(acc.getId());
        save();
        return payout;
    }

    private void record(Account acc, String type, BigDecimal amount, String details) {
        acc.getHistory().add(new Transaction(type, amount, acc.getBalance(), details));
    }

    private void checkCanSpend(Account acc, BigDecimal amount) throws BankException {
        if (acc.getBalance().subtract(amount).compareTo(acc.minBalance()) < 0) {
            if (acc.isSavings()) {
                throw new BankException("Denied. Savings account must keep at least "
                        + Format.money(Account.SAVINGS_MIN_BALANCE) + ".");
            }
            throw new BankException("Insufficient balance.");
        }
    }

    private void save() throws BankException {
        try {
            DataStore.save(data);
        } catch (IOException e) {
            throw new BankException("Could not save data: " + e.getMessage());
        }
    }
}
