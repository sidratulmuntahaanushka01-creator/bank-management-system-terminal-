
public class DetailsPage {

    public static void show(Account acc) {
        System.out.println("\n===== ACCOUNT DETAILS =====");
        System.out.println("Account No : " + acc.getAccNo());
        System.out.println("Name       : " + acc.getName());
        System.out.println("Phone      : " + acc.getPhone());
        System.out.println("Email      : " + acc.getEmail());
        System.out.println("Type       : " + acc.getType());
        if (acc.isSavings()) {
            System.out.println("Interest   : " + Account.SAVINGS_RATE + "% per year");
            System.out.println("Min balance: " + Format.money(Account.SAVINGS_MIN_BALANCE));
        }
        System.out.println("Balance    : " + Format.money(acc.getBalance()));
    }
}
