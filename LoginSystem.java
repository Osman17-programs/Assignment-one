import java.io.Console;

public class LoginSystem {
    public static boolean authenticate() {
        Console console = System.console();
        
        if (console == null) {
            System.out.println("No console available. Please run in a terminal (e.g., cmd or VS Code terminal).");
            return false;
        }

        String correctUser = "admin";
        String correctPass = "pass123";
        int attempts = 0;

        System.out.println("--- System Login ---");
        while (attempts < 3) {
            System.out.print("Username: ");
            String username = console.readLine();

            System.out.print("Password (input is hidden): ");
            char[] passwordChars = console.readPassword();
            String password = new String(passwordChars);

            if (username.equals(correctUser) && password.equals(correctPass)) {
                System.out.println("Login successful!\n");
                return true;
            } else {
                attempts++;
                System.out.println("Invalid credentials. Attempts left: " + (3 - attempts));
            }
        }
        return false;
    }
}