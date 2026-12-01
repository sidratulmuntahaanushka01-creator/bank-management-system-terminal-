import java.util.List;


public class HistoryPage {

    public static void show(BankService service, Account acc) {
        System.out.println("\n===== TRANSACTION HISTORY =====");
        List<Transaction> list = service.getHistory(acc);
        if (list.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }
        Format.line();
        System.out.printf("%-20s %-13s %14s %14s  %s%n", "Date", "Type", "Amount", "Balance", "Details");
        Format.line();
        for (Transaction t : list) {
            System.out.printf("%-20s %-13s %14s %14s  %s%n",
                    Format.date(t.createdAt), t.type,
                    Format.money(t.amount), Format.money(t.balanceAfter), t.details);
        }
        Format.line();
        System.out.println("Total transactions: " + list.size());
    }
}
