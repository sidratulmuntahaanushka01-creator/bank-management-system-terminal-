import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/** Everything that gets saved to the file: all accounts + the last used id. */
public class BankData implements Serializable {
    private static final long serialVersionUID = 1L;

    public final Map<Integer, Account> accounts = new HashMap<>();
    public int lastId = 100000;      // first account will be AC100001
}
