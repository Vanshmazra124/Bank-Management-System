package banking_system;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class FileHandler {

    private static final String DATA_FILE = "accounts.dat";

    @SuppressWarnings("unchecked")
    public static void saveAccounts(Map<String, Account> accounts) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new BufferedOutputStream(new FileOutputStream(DATA_FILE)))) {
            oos.writeObject(accounts);
        }
    }

    @SuppressWarnings("unchecked")
    public static Map<String, Account> loadAccounts() {
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            return new HashMap<>();
        }
        try (ObjectInputStream ois = new ObjectInputStream(
                new BufferedInputStream(new FileInputStream(file)))) {
            Object obj = ois.readObject();
            if (obj instanceof Map) {
                return (Map<String, Account>) obj;
            }
        } catch (FileNotFoundException e) {
            System.err.println("[FileHandler] Data file not found: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.err.println("[FileHandler] Class mismatch during load: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("[FileHandler] IO error while loading: " + e.getMessage());
        }
        return new HashMap<>();
    }

    public static String getDataFilePath() {
        return new File(DATA_FILE).getAbsolutePath();
    }
}