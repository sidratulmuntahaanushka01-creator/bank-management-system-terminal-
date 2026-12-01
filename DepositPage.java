import java.math.BigDecimal;

public class DepositPage {

    public static void show(BankService service, Account acc) {
        System.out.println("\n===== DEPOSIT =====");
        BigDecimal amount = InputHelper.readAmount("Amount to deposit: ");
        try {
            service.deposit(acc, amount);
            System.out.println("Deposited " + Format.money(amount)
                    + ". New balance: " + Format.money(acc.getBalance()));
        } catch (BankException e) {
            System.out.println(e.getMessage());
        }
    }
}
