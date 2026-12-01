
public class EditProfilePage {

    public static void show(BankService service, Account acc) {
        while (true) {
            System.out.println("\n===== EDIT PROFILE =====");
            System.out.println("1. Change name");
            System.out.println("2. Change phone");
            System.out.println("3. Change email");
            System.out.println("4. Change password");
            System.out.println("0. Back");
            int choice = InputHelper.readInt("Choose an option: ");

            switch (choice) {
                case 1: changeName(service, acc); break;
                case 2: changePhone(service, acc); break;
                case 3: changeEmail(service, acc); break;
                case 4: changePassword(service, acc); break;
                case 0: return;
                default: System.out.println("Invalid option.");
            }
        }
    }

    private static void changeName(BankService service, Account acc) {
        String old = acc.getName();
        acc.setName(InputHelper.readNonEmpty("New name: "));
        try {
            service.updateProfile(acc);
            System.out.println("Name updated.");
        } catch (BankException e) {
            acc.setName(old);
            System.out.println(e.getMessage());
        }
    }

    private static void changePhone(BankService service, Account acc) {
        String old = acc.getPhone();
        acc.setPhone(InputHelper.readPhone("New phone: "));
        try {
            service.updateProfile(acc);
            System.out.println("Phone updated.");
        } catch (BankException e) {
            acc.setPhone(old);
            System.out.println(e.getMessage());
        }
    }

    private static void changeEmail(BankService service, Account acc) {
        String old = acc.getEmail();
        acc.setEmail(InputHelper.readEmail("New email: "));
        try {
            service.updateProfile(acc);
            System.out.println("Email updated.");
        } catch (BankException e) {
            acc.setEmail(old);
            System.out.println(e.getMessage());
        }
    }

    private static void changePassword(BankService service, Account acc) {
        String current = InputHelper.readLine("Current password: ");
        if (!service.verifyPassword(acc, current)) {
            System.out.println("Wrong current password.");
            return;
        }
        String newPass = InputHelper.readPassword("New password (min 4 chars): ");
        String confirm = InputHelper.readLine("Confirm new password: ");
        if (!newPass.equals(confirm)) {
            System.out.println("Passwords do not match.");
            return;
        }
        try {
            service.changePassword(acc, newPass);
            System.out.println("Password changed.");
        } catch (BankException e) {
            System.out.println(e.getMessage());
        }
    }
}
