import java.math.BigDecimal;


public class TransferPage {

    public static void show(BankService service, Account acc) {
        System.out.println("\n===== TRANSFER MONEY =====");
        String toNo = InputHelper.readNonEmpty("Receiver account number: ");

        Account to = service.findAccount(toNo);
        if (to == null) {
            System.out.println("Receiver account not found.");
            return;
        }
        if (to.getId() == acc.getId()) {
            System.out.println("You cannot transfer to your own account.");
            return;
        }
        System.out.println("Receiver: " + to.getName() + " (" + to.getAccNo() + ")");
        BigDecimal amount = InputHelper.readAmount("Amount to transfer: ");

        String confirm = InputHelper.readLine("Send " + Format.money(amount)
                + " to " + to.getName() + "? (y/n): ");
        if (!confirm.equalsIgnoreCase("y")) {
            System.out.println("Transfer cancelled.");
            return;
        }

        try {
            service.transfer(acc, to, amount);
            System.out.println("Transfer successful. New balance: " + Format.money(acc.getBalance()));
        } catch (BankException e) {
            System.out.println(e.getMessage());
        }
    }
}
