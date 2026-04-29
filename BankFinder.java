import java.net.URL;
import java.util.Scanner;

public class BankFinder {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("--- Bank Search Tool ---");
        System.out.print("Enter the first 3 digits: ");
        String code = input.next();

        try {
            String urlAddress = "https://ewib.nbp.pl/plewibnra?dokNazwa=plewibnra.txt";
            URL nbpUrl = new URL(urlAddress);
            Scanner fileScanner = new Scanner(nbpUrl.openStream());

            boolean found = false;

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                if (line.startsWith(code)) {
                    System.out.println("Result: " + line);
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("No bank found with this code.");
            }

            fileScanner.close();
            input.close();

        } catch (Exception e) {
            System.err.println("Connection error! Please check your internet.");
        }
    }
}