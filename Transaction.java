import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/** One line in the transaction history. */
public class Transaction implements Serializable {
    private static final long serialVersionUID = 1L;

    public final String type;
    public final BigDecimal amount;
    public final BigDecimal balanceAfter;
    public final String details;
    public final Date createdAt;

    public Transaction(String type, BigDecimal amount, BigDecimal balanceAfter, String details) {
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.details = details;
        this.createdAt = new Date();
    }
}
