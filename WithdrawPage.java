import java.math.BigDecimal;


public class WithdrawPage {

    public static void show(BankService service, Account acc) {
        System.out.println("\n===== WITHDRAW =====");
        System.out.println("Current balance: " + Format.money(acc.getBalance()));
        BigDecimal amount = InputHelper.readAmount("Amount to withdraw: ");
        try {
            service.withdraw(acc, amount);
            System.out.println("Withdrawn " + Format.money(amount)
                    + ". New balance: " + Format.money(acc.getBalance()));
        } catch (BankException e) {
            System.out.println(e.getMessage());
        }
    }
}
