package additionalExpanded;

public class InputValidator {

    public static boolean isEmpty(String input) {
        if (input == null || input.trim().isEmpty()) {
            System.out.println("Input cannot be empty.");
            return true;
        }
        return false;
    }

    public static boolean isValidNumber(String input) {
        try {
            Integer.parseInt(input);
            return true;
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format.");
            return false;
        }
    }

    public static boolean isPositiveNumber(int number) {
        if (number <= 0) {
            System.out.println("Number must be greater than zero.");
            return false;
        }
        return true;
    }

    public static boolean isValidPhone(String phone) {
        if (phone.matches("\\d{10}")) {
            return true;
        } else {
            System.out.println("Invalid phone number format.");
            return false;
        }
    }

    public static boolean isValidEmail(String email) {
        if (email.contains("@") && email.contains(".")) {
            return true;
        } else {
            System.out.println("Invalid email format.");
            return false;
        }
    }

    public static boolean isValidId(String id) {
        if (id != null && id.length() >= 4) {
            return true;
        } else {
            System.out.println("Invalid ID.");
            return false;
        }
    }

}

