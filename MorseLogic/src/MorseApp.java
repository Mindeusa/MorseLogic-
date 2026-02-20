import java.util.Scanner;

public class MorseApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MorseLogic logic = new MorseLogic();

        System.out.print("Enter a text or Morse code: ");
        String input = scanner.nextLine();

        try {
            if(input.contains(".") || input.contains("-")){
                System.out.print("Translation: " + logic.toEnglish(input));
            }
            else {
                System.out.println(logic.toMorse(input));
            }
        }
        catch (IllegalArgumentException e) {
            System.out.println("Invalid input. Please try again.");
        }

        scanner.close();
    }
}
