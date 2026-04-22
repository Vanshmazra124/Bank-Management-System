package banking_system;

import java.util.Random;
import java.util.regex.Pattern;

public final class Utils {

    private Utils() {}

    private static final Random RANDOM = new Random();

    public static String generateAccountNumber() {
        int suffix = 100000 + RANDOM.nextInt(900000);
        return "10" + suffix;
    }

    public static boolean isValidAmount(String input) {
        if (input == null || input.trim().isEmpty()) return false;
        try {
            double val = Double.parseDouble(input.trim());
            return val > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static double parseAmount(String input) {
        return Double.parseDouble(input.trim());
    }

    public static boolean isValidName(String name) {
        if (name == null || name.trim().isEmpty()) return false;
        return Pattern.matches("[a-zA-Z ]+", name.trim());
    }

    public static boolean isValidPassword(String password) {
        return password != null && password.length() >= 4;
    }

    public static String formatCurrency(double amount) {
        return String.format("%,.2f", amount);
    }
}