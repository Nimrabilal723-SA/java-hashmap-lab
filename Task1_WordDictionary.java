import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;
import java.util.Scanner;
import java.io.File;

public class Task1_WordDictionary {

    static class WordInfo {
        int frequency;
        TreeSet<Integer> lineNumbers;

        public WordInfo() {
            frequency = 0;
            lineNumbers = new TreeSet<>();
        }

        public void addOccurrence(int lineNumber) {
            frequency++;
            lineNumbers.add(lineNumber);
        }

        @Override
        public String toString() {
            return "Frequency: " + frequency + ", Lines: " + lineNumbers;
        }
    }

    public static void main(String[] args) {
        HashMap<String, WordInfo> dictionary = new HashMap<>();

        try {
            Scanner scanner = new Scanner(new File("document.txt"));
            int lineNumber = 0;

            while (scanner.hasNextLine()) {
                lineNumber++;
                String line = scanner.nextLine().toLowerCase();
                String cleaned = line.replaceAll("[^a-z0-9 ]", "");
                String[] words = cleaned.trim().split("\\s+");

                for (String word : words) {
                    if (!word.isEmpty()) {
                        if (!dictionary.containsKey(word)) {
                            dictionary.put(word, new WordInfo());
                        }
                        dictionary.get(word).addOccurrence(lineNumber);
                    }
                }
            }

            scanner.close();

        } catch (Exception e) {
            System.out.println("Could not open file: " + e.getMessage());
            return;
        }

        System.out.println("Word Dictionary:");
        System.out.println("----------------");

        for (Map.Entry<String, WordInfo> entry : dictionary.entrySet()) {
            System.out.println("Word: " + entry.getKey() + " -> " + entry.getValue());
        }
    }
}
