import java.math.BigDecimal;


public class InterestPage {

    public static void show(BankService service, Account acc) {
        System.out.println("\n===== SAVINGS INTEREST =====");
        BigDecimal interest = service.calculateInterest(acc);
        System.out.println("Interest at " + Account.SAVINGS_RATE + "% on "
                + Format.money(acc.getBalance()) + " = " + Format.money(interest));
        if (interest.signum() <= 0) return;

        String answer = InputHelper.readLine("Add this interest to your balance? (y/n): ");
        if (!answer.equalsIgnoreCase("y")) {
            System.out.println("Cancelled.");
            return;
        }
        try {
            BigDecimal added = service.addInterest(acc);
            System.out.println("Interest " + Format.money(added)
                    + " added. New balance: " + Format.money(acc.getBalance()));
        } catch (BankException e) {
            System.out.println(e.getMessage());
        }
    }
}
