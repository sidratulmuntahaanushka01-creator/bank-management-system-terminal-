import java.math.BigDecimal;


public class DeleteAccountPage {

    
    public static boolean show(BankService service, Account acc) {
        System.out.println("\n===== DELETE ACCOUNT =====");
        System.out.println("WARNING: this permanently deletes your account and its full history.");
        System.out.println("Any remaining balance will be paid out to you in cash.");
        System.out.println("Current balance: " + Format.money(acc.getBalance()));

        String pass = InputHelper.readLine("Enter your password to continue (Enter to cancel): ");
        if (pass.isEmpty()) {
            System.out.println("Cancelled.");
            return false;
        }
        if (!service.verifyPassword(acc, pass)) {
            System.out.println("Wrong password. Account NOT deleted.");
            return false;
        }

        String confirm = InputHelper.readLine("Type DELETE (in capital letters) to confirm: ");
        if (!confirm.equals("DELETE")) {
            System.out.println("Cancelled. Account NOT deleted.");
            return false;
        }

        try {
            BigDecimal payout = service.deleteAccount(acc);
            System.out.println("Account " + acc.getAccNo() + " has been deleted.");
            System.out.println("Please collect your remaining balance: " + Format.money(payout));
            return true;
        } catch (BankException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
}
