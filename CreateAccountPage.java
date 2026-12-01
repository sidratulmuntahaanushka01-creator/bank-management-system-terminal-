import java.math.BigDecimal;
public class CreateAccountPage {

    public static void show(BankService service) {
        System.out.println("\n===== CREATE ACCOUNT =====");
        String name = InputHelper.readNonEmpty("Full name: ");
        String phone = InputHelper.readPhone("Phone number: ");
        String email = InputHelper.readEmail("Email: ");

        System.out.println("Account type:");
        System.out.println("  1. Savings (" + Account.SAVINGS_RATE + "% interest, minimum balance "
                + Format.money(Account.SAVINGS_MIN_BALANCE) + ")");
        System.out.println("  2. Current (no minimum balance)");
        int t;
        do {
            t = InputHelper.readInt("Choose type (1/2): ");
        } while (t != 1 && t != 2);
        String type = (t == 1) ? "SAVINGS" : "CURRENT";

        String password = InputHelper.readPassword("Set a password (min 4 chars): ");
        String confirm = InputHelper.readLine("Confirm password: ");
        if (!password.equals(confirm)) {
            System.out.println("Passwords do not match. Account not created.");
            return;
        }

        BigDecimal opening;
        if (type.equals("SAVINGS")) {
            while (true) {
                opening = InputHelper.readAmount("Opening deposit (min "
                        + Format.money(Account.SAVINGS_MIN_BALANCE) + "): ");
                if (opening.compareTo(Account.SAVINGS_MIN_BALANCE) >= 0) break;
                System.out.println("Savings account needs at least "
                        + Format.money(Account.SAVINGS_MIN_BALANCE) + ".");
            }
        } else {
            opening = InputHelper.readOptionalAmount("Opening deposit (press Enter to skip): ");
        }

        try {
            Account acc = service.createAccount(name, phone, email, password, type, opening);
            System.out.println("\nAccount created successfully!");
            System.out.println("Your account number is: " + acc.getAccNo()
                    + "  (keep it safe, you need it to login)");
        } catch (BankException e) {
            System.out.println(e.getMessage());
        }
    }
}
