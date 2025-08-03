import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import java.io.File;

public class SignupHandler {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter name: ");
        String name = sc.nextLine();
        System.out.print("Enter email: ");
        String email = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();

        try {
            File file = new File("users.csv");
            boolean fileExists = file.exists();

            FileWriter writer = new FileWriter(file, true);
            if (!fileExists) {
                writer.write("name,email,password\n");
            }
            writer.write(name + "," + email + "," + password + "\n");
            writer.close();

            System.out.println("Signup successful. User saved to CSV.");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }

        sc.close();
    }
}
