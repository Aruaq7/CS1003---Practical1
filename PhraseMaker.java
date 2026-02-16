import java.io.IOException;
import java.util.Arrays;
import java.util.Scanner;

public class PhraseMaker {
    private static Scanner reader = new Scanner(System.in);

    public static void main(String[] args) {
        try {
            Dictionary dictionary = new Dictionary(args[0]);
            Contractions contractions = null;
            if((args[1]) != null) {
                contractions = new Contractions(args[1]);
            }
            boolean valid1 = false;

            while (!valid1) {
                System.out.printf("Please choose an option:%n[1] Swap vowels%n[2] Add vowels%n[Q] Quit%n");
                String option = reader.nextLine().toUpperCase();

                switch (option) {
                    case "1":
                        valid1 = case1(dictionary, contractions);
                        break;
                    case "2":
                        valid1 = case2(dictionary, contractions);
                        break;
                    case "Q":
                        System.out.println("Quitting. Goodbye.");
                        valid1 = true;
                        break;
                    default:
                        System.out.println("Invalid option.");
                        break;
                }
            }
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("usage: java Main <file> [file]");
        }
        catch (IOException e) {
            System.out.println("Could not read file. " + e);
        }
    }
    public static String getInput() {
        System.out.println("Please enter text or choose an option:");
        System.out.printf("[D] Done%n[Q] Quit%n");

        String input = reader.nextLine().toLowerCase();
        return input;
    }

    public static boolean getValid(String[] words, String input, Dictionary dictionary) {
        boolean allValid = true;
        
        for (String word : words) {
            if (!dictionary.checkWord(word)) {
                System.out.println("Please correct spelling mistakes and try again.");
                allValid = false;
                break;
            }
        }
        return allValid;
    }
    public static boolean continueOrQuitSwitch(String input) {
        boolean valid1 = false;
        switch (input) {
            case "d":
                valid1 = false;
                break;
            case "q":
                System.out.println("Quitting. Goodbye.");
                valid1 = true;
                break;
            default:
                valid1 = true;
                break;
        }
        return valid1;
    }
    public static boolean case1(Dictionary dictionary, Contractions contractions) {
        String input = "";
        while (!(input.equals("d") || input.equals("q"))) {
            input = getInput();

            if (!input.equals("d") && !input.equals("q")) {
                String[] words = input.split(" ");
                words = contractions.parseContractions(words);
                System.out.println(Arrays.toString(words));
                boolean allValid = getValid(words, input, dictionary);
                if (allValid) {
                    VowelSwapper vowelSwapper = new VowelSwapper(dictionary);
                    vowelSwapper.getAlternativePhrases(words);
                }
            }

        }
        return(continueOrQuitSwitch(input));
    }
    public static boolean case2(Dictionary dictionary, Contractions contractions) {
        String input = "";
        while (!(input.equals("d") || input.equals("q"))) {
            input = getInput();

            if (!input.equals("d") && !input.equals("q")) {
                String[] words = input.split(" ");
                words = contractions.parseContractions(words);
                System.out.println(Arrays.toString(words));
                boolean allValid = getValid(words, input, dictionary);
                if (allValid) {
                    VowelAdder vowelAdder = new VowelAdder(dictionary);
                    vowelAdder.getAlternativePhrases(words);
                }
            }

        }
        return(continueOrQuitSwitch(input));
    }
}
