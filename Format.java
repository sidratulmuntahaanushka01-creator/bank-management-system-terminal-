import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;

/** Small helpers to print money, dates and lines. */
public class Format {

    public static String money(BigDecimal v) {
        return String.format("%,.2f", v);
    }

    public static String date(Date d) {
        return new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(d);
    }

    public static void line() {
        System.out.println("--------------------------------------------------------------------------------");
    }
}
