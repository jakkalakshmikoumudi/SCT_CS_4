import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class KeyloggerSimulator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== Keylogger Simulator ===");
        System.out.print("Enter text: ");

        String input = sc.nextLine();

        try {
            FileWriter writer = new FileWriter("keystrokes.txt");
            writer.write(input);
            writer.close();

            System.out.println("Input saved to keystrokes.txt");
        }
        catch (IOException e) {
            System.out.println("Error writing file.");
        }

        sc.close();
    }
}
