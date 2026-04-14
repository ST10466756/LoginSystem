import java.util.Scanner;

public class LoginSystem {

    static String username;
    static String password;
    static String cellNumber;

    
    public static boolean checkUserName(String user) {
        return user.contains("_") && user.length() <= 5;
    }

   
    public static boolean checkPasswordComplexity(String pass) {
        boolean hasLength = pass.length() >= 8;
        boolean hasUpper = pass.matches(".*[A-Z].*");
        boolean hasNumber = pass.matches(".*[0-9].*");
        boolean hasSpecial = pass.matches(".*[!@#$%^&*(),.?\":{}|<>].*");

        return hasLength && hasUpper && hasNumber && hasSpecial;
    }

   
    public static boolean checkCellPhoneNumber(String cell) {
        return cell.matches("^\\+27[0-9]{9}$");
    }

   
    public static boolean loginUser(String user, String pass) {
        return user.equals(username) && pass.equals(password);
    }

    
    public static String returnLoginStatus(boolean success) {
        if (success) {
            return "Welcome, it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }


    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=== REGISTRATION ===");

        System.out.print("Enter username: ");
        username = input.nextLine();

        System.out.print("Enter password: ");
        password = input.nextLine();

       
        System.out.print("Enter cell number: ");
        cellNumber = input.nextLine();

        System.out.println("\n=== VALIDATION ===");

       
        if (checkUserName(username)) {
            System.out.println("Username accepted.");
        } else {
            System.out.println("Username is not correctly formatted. It must include an underscore and be no longer than 5 characters.");
        }

      
        if (checkPasswordComplexity(password)) {
            System.out.println("Password accepted.");
        } else {
            System.out.println("Password is not correctly formatted. It must be at least 8 characters, include a capital letter, number, and special character.");
        }

       
        if (checkCellPhoneNumber(cellNumber)) {
            System.out.println("Cell number accepted.");
        } else {
            System.out.println("Cell number is not valid. It must start with +27 and contain 9 digits after it.");
        }

        System.out.println("\n=== LOGIN ===");

        System.out.print("Enter username: ");
        String loginUser = input.nextLine();

        System.out.print("Enter password: ");
        String loginPass = input.nextLine();

        boolean success = loginUser(loginUser, loginPass);

        System.out.println(returnLoginStatus(success));
    }
}