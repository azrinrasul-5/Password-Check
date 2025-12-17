import java.util.Scanner;
public class Main {

    public static boolean isValidPassword(String password) {
        if (password.length() < 8) {
            return false;
        }

        int digitCount = 0;
        boolean hasSpecialChar = false;

        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);

            if (Character.isLetterOrDigit(ch)) {

                // Rule 3: Count digits
                if (Character.isDigit(ch)) {
                    digitCount++;
                }
            }
            else {
                //assuming all non-alphanumeric characters are special
                hasSpecialChar = true;
            }
        }
        return digitCount >= 1 && hasSpecialChar;
    }

    public static void main(String[] args) {
            //pass input
            //Scanner scanner = new Scanner(System.in);
            //System.out.print("Enter a password to check: ");
            //String password = scanner.nextLine();

            String password1 = "password123";
            String password2 = "pa$$4ord31";
            String password3 = "p@ssw&rd235";
            String password4 = "p@sswo14";

            //Checking
            if (isValidPassword(password4)) {
                System.out.println("The password is valid.");
            } else {
                System.out.println("The password is not valid.");
            }
           // scanner.close();
        }
    }
