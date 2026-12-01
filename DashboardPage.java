
public class DashboardPage {

    public static void show(BankService service, Account acc) {
        while (true) {
            System.out.println("\n===== ACCOUNT MENU (" + acc.getAccNo() + " | " + acc.getType() + ") =====");
            System.out.println("1. View account details / balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer money");
            System.out.println("5. Transaction history");
            System.out.println("6. Edit profile");
            if (acc.isSavings()) System.out.println("7. Add yearly interest (savings)");
            System.out.println("8. Delete my account");
            System.out.println("0. Logout");
            int choice = InputHelper.readInt("Choose an option: ");

            switch (choice) {
                case 1: DetailsPage.show(acc); break;
                case 2: DepositPage.show(service, acc); break;
                case 3: WithdrawPage.show(service, acc); break;
                case 4: TransferPage.show(service, acc); break;
                case 5: HistoryPage.show(service, acc); break;
                case 6: EditProfilePage.show(service, acc); break;
                case 7:
                    if (acc.isSavings()) InterestPage.show(service, acc);
                    else System.out.println("Invalid option. Try again.");
                    break;
                case 8:
                    if (DeleteAccountPage.show(service, acc)) return;   // account is gone
                    break;
                case 0:
                    System.out.println("Logged out.");
                    return;
                default: System.out.println("Invalid option. Try again.");
            }
        }
    }
}
