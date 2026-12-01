import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class DataStore {

    private static final String FILE = "bank_data.ser";

    public static BankData load() {
        File f = new File(FILE);
        if (f.exists()) {
            try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(f))) {
                return (BankData) in.readObject();
            } catch (Exception e) {
                System.out.println("Could not read saved data (" + e.getMessage() + "). Starting fresh.");
            }
        }
        return new BankData();
    }


    public static void save(BankData data) throws IOException {
        String tmp = FILE + ".tmp";
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(tmp))) {
            out.writeObject(data);
        }
        Files.move(Paths.get(tmp), Paths.get(FILE), StandardCopyOption.REPLACE_EXISTING);
    }
}
