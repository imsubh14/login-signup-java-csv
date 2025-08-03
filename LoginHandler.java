import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class LoginHandler {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter email: ");
        String inputEmail = sc.nextLine();
        System.out.print("Enter password: ");
        String inputPassword = sc.nextLine();

        boolean loginSuccess = false;

        try (BufferedReader reader = new BufferedReader(new FileReader("users.csv"))) {
            String line;
            reader.readLine();
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                String email = data[1];
                String password = data[2];

                if (email.equals(inputEmail) && password.equals(inputPassword)) {
                    loginSuccess = true;
                    break;
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        if (loginSuccess) {
            System.out.println("Login successful.");
        } else {
            System.out.println("Invalid email or password.");
        }

        sc.close();
    }
}
