
public class LoginPage {

    public static void show(BankService service) {
        System.out.println("\n===== LOGIN =====");
        String accNo = InputHelper.readNonEmpty("Account number: ");

        Account acc = service.findAccount(accNo);
        if (acc == null) {
            System.out.println("Account not found.");
            return;
        }

        for (int attempt = 1; attempt <= 3; attempt++) {
            String pass = InputHelper.readLine("Password: ");
            if (service.verifyPassword(acc, pass)) {
                System.out.println("\nLogin successful. Welcome, " + acc.getName() + "!");
                DashboardPage.show(service, acc);
                return;
            }
            System.out.println("Wrong password. Attempts left: " + (3 - attempt));
        }
        System.out.println("Too many failed attempts. Returning to main menu.");
    }
}
