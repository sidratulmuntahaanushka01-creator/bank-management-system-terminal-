import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;


public class Account implements Serializable {
    private static final long serialVersionUID = 1L;

    public static final BigDecimal SAVINGS_RATE = new BigDecimal("4.0");            // % per year
    public static final BigDecimal SAVINGS_MIN_BALANCE = new BigDecimal("500.00");  // must remain

    private int id;
    private String name;
    private String phone;
    private String email;
    private String passwordHash;
    private String type;                     
    private BigDecimal balance = BigDecimal.ZERO.setScale(2);
    private final List<Transaction> history = new ArrayList<>();

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }
    public List<Transaction> getHistory() { return history; }

    
    public String getAccNo() { return "AC" + id; }

    public boolean isSavings() { return "SAVINGS".equals(type); }

    public BigDecimal minBalance() {
        return isSavings() ? SAVINGS_MIN_BALANCE : BigDecimal.ZERO;
    }

    
    public static int parseAccNo(String text) {
        String s = text.trim().toUpperCase();
        if (s.startsWith("AC")) s = s.substring(2);
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
