
public class Main {

    public static void main(String[] args) {
        BankService service = new BankService();

        System.out.println("==========================================");
        System.out.println("      WELCOME TO BANK MANAGEMENT SYSTEM");
        System.out.println("==========================================");

        while (true) {
            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Create Account");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            int choice = InputHelper.readInt("Choose an option: ");

            switch (choice) {
                case 1: CreateAccountPage.show(service); break;
                case 2: LoginPage.show(service); break;
                case 3:
                    System.out.println("Thank you for using our bank. Goodbye!");
                    return;
                default: System.out.println("Invalid option. Try again.");
            }
        }
    }
}
