import java.util.Scanner;

public class PasswordValidator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter password= ");
        String password = sc.nextLine();

        if (password.length() < 8) {
            System.out.println("Password invalid: must be at least 8 characters long");

        } else if (!password.matches("[A-Z]")) {
            System.out.println("Password invalid: Contains at least one Uppercase letter ");
        } else if (!password.matches("[a-z]")) {
            System.out.println("Password invalid: Contains at least one Lowercase letter");
        } else if (!password.matches("[0-9]")) {
            System.out.println("Password invalid: Contains at least one digit");
        } else if (!password.matches("[!@#$%^&*()] ")) {
            System.out.println("Password invalid: Contains at least one special character ");
        } else {
            System.out.println("Password valid.");
        }
        sc.close();
    }
}
