import java.util.Random;
import java.util.Scanner;
import static java.lang.System.*;

public class GuessingGame {
    private int targetNumber;
    private int maxAttempts;
    private int attemptsMade;

    public GuessingGame(int min, int max, int maxAttempts) {
        Random random = new Random();
        this.targetNumber = random.nextInt((max - min) + 1) + min;
        this.maxAttempts = maxAttempts;
        this.attemptsMade = 0;
    }

    public void start() {
        out.println("=== MIRESEVINI NE LOJEN: GJEJ NUMRIN ===");
        out.println("Kam menduar nje numer nga 1 deri ne 100.");
        out.println("Ju keni " + maxAttempts + " tentativa per ta gjetur ate.\n");

        boolean hasWon = false;
        Scanner inputScanner = new Scanner(in);

        //Loop
        while (attemptsMade < maxAttempts) {
            attemptsMade++;
            out.print("Tentativa " + attemptsMade + ": Shkruani parashikimin tuaj: ");

            if (!inputScanner.hasNextInt()) {
                out.println("Ju lutem vendosni vetem numra valide!");
                inputScanner.next(); // Pastron inputin e gabuar
                attemptsMade--; // Mos e llogarit si tentative te vlefshme
                continue;
            }

            int guess = inputScanner.nextInt();

            //If-Else
            if (guess == targetNumber) {
                hasWon = true;
                break;
            } else if (guess < targetNumber) {
                out.println("Jo, numri im eshte ME I MADH.");
            } else {
                out.println("Jo, numri im eshte ME I VOGEL.");
            }

            out.println("Ju kane mbetur edhe " + (maxAttempts - attemptsMade) + " tentativa.\n");
        }

        out.println("---------------------------------------------");
        if (hasWon) {
            out.println("URIME! Ju e gjetet numrin " + targetNumber + " me " + attemptsMade + " tentativa!");
        } else {
            out.println("LOJA MBARON! Ju nuk i realizuat dot tentativat.");
            out.println("Numri i sakte ishte: " + targetNumber);
        }
        out.println("---------------------------------------------");
    }
}