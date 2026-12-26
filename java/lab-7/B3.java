import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;

// Abstract base class (Abstraction)
abstract class VowelCounter {
    public abstract void processSentence(String sentence);
    public abstract void displayTotalCounts();
}

// Concrete class implementing the abstract methods
class SentenceVowelCounter extends VowelCounter {
    // Encapsulation: private data structure to store total counts
    private Map<Character, Integer> totalCounts;

    // Constructor
    public SentenceVowelCounter() {
        totalCounts = new HashMap<>();
        totalCounts.put('a', 0);
        totalCounts.put('e', 0);
        totalCounts.put('i', 0);
        totalCounts.put('o', 0);
        totalCounts.put('u', 0);
    }

    // Method to process a single sentence
    @Override
    public void processSentence(String sentence) {
        Map<Character, Integer> currentCounts = new HashMap<>();
        currentCounts.put('a', 0);
        currentCounts.put('e', 0);
        currentCounts.put('i', 0);
        currentCounts.put('o', 0);
        currentCounts.put('u', 0);

        // Count vowels in the sentence
        for (char ch : sentence.toLowerCase().toCharArray()) {
            if (currentCounts.containsKey(ch)) {
                currentCounts.put(ch, currentCounts.get(ch) + 1);
                totalCounts.put(ch, totalCounts.get(ch) + 1);
            }
        }

        // Display counts for this sentence
        System.out.println("Vowel counts for this sentence:");
        for (Map.Entry<Character, Integer> entry : currentCounts.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }

    // Method to display total counts across all sentences
    @Override
    public void displayTotalCounts() {
        System.out.println("\nTotal vowel counts across all sentences:");
        for (Map.Entry<Character, Integer> entry : totalCounts.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}

// Main class to test
public class B3{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Polymorphism: abstract class reference pointing to subclass
        VowelCounter counter = new SentenceVowelCounter();

        while (true) {
            System.out.print("Enter a sentence (or type 'quit' to exit): ");
            String sentence = sc.nextLine();

            if (sentence.equalsIgnoreCase("quit")) {
                break;
            }

            counter.processSentence(sentence);
        }

        // Display total counts after user quits
        counter.displayTotalCounts();

        sc.close();
    }
}