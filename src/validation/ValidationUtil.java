package validation;

import java.util.regex.Pattern;

public class ValidationUtil {

    public static boolean isValidName(String name) {
        return name.matches("[A-Za-z ]+");
    }

    public static boolean isValidEmail(String email) {
        String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        return Pattern.matches(regex, email);
    }

    public static boolean isValidPhone(String phone) {
        return phone.matches("[6-9][0-9]{9}");
    }

    public static boolean isValidAge(int age) {
        return age >= 18 && age <= 60;
    }

    public static boolean isValidSalary(double salary) {
        return salary > 0;
    }

    public static boolean isValidGender(String gender) {
        return gender.equalsIgnoreCase("Male")
                || gender.equalsIgnoreCase("Female")
                || gender.equalsIgnoreCase("Other");
    }

}