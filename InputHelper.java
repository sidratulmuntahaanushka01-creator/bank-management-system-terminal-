import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;


public class InputHelper {

    private static final Scanner sc = new Scanner(System.in);
    private static final BigDecimal MAX_AMOUNT = new BigDecimal("1000000000");

    public static String readLine(String prompt) {
        System.out.print(prompt);
        if (!sc.hasNextLine()) {                 // input closed (Ctrl+D / Ctrl+Z)
            System.out.println("\nInput closed. Goodbye!");
            System.exit(0);
        }
        return sc.nextLine().trim();
    }

    public static String readNonEmpty(String prompt) {
        while (true) {
            String s = readLine(prompt);
            if (!s.isEmpty()) return s;
            System.out.println("This field cannot be empty.");
        }
    }

    public static int readInt(String prompt) {
        while (true) {
            String s = readLine(prompt);
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

   
    public static BigDecimal readAmount(String prompt) {
        while (true) {
            BigDecimal v = parseAmount(readLine(prompt));
            if (v != null) return v;
        }
    }

   
    public static BigDecimal readOptionalAmount(String prompt) {
        while (true) {
            String s = readLine(prompt);
            if (s.isEmpty()) return BigDecimal.ZERO.setScale(2);
            BigDecimal v = parseAmount(s);
            if (v != null) return v;
        }
    }

    private static BigDecimal parseAmount(String s) {
        try {
            BigDecimal v = new BigDecimal(s).setScale(2, RoundingMode.HALF_UP);
            if (v.signum() <= 0) {
                System.out.println("Amount must be greater than 0.");
                return null;
            }
            if (v.compareTo(MAX_AMOUNT) > 0) {
                System.out.println("Amount is too large (max 1,000,000,000).");
                return null;
            }
            return v;
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid amount.");
            return null;
        }
    }

    public static String readPhone(String prompt) {
        while (true) {
            String s = readLine(prompt);
            if (s.matches("\\d{7,15}")) return s;
            System.out.println("Phone must be 7-15 digits.");
        }
    }

    public static String readEmail(String prompt) {
        while (true) {
            String s = readLine(prompt);
            if (s.matches("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$")) return s;
            System.out.println("Invalid email format.");
        }
    }

    public static String readPassword(String prompt) {
        while (true) {
            String s = readLine(prompt);
            if (s.length() >= 4) return s;
            System.out.println("Password must be at least 4 characters.");
        }
    }
}
