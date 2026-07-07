package util;

public class ValidationUti {

    public static boolean isValidPhone(String phone) {
        return phone != null && phone.matches("\\d{11}");
    }

    public static boolean isValidPin(String pin) {
        return pin != null && pin.matches("\\d{4}");
    }
}
