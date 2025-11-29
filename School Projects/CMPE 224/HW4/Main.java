//-----------------------------------------------------
// Title: Main class
// Author: Özgür Basık
// ID: 14662039292
// Section: 2
// Assignment: 4
// Description: user interaction with the trie data structure
//-----------------------------------------------------

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Trie trie = new Trie();
        FileReader fileReader = new FileReader();

        String fileName = scanner.nextLine().trim();
        fileReader.readFileAndInsertIntoTrie(fileName, trie);

        while (true) {
            String input = scanner.nextLine().trim();
            String[] parts = input.split("\\s+", 2); // Split the input into command and argument(s)
            String option = parts[0].toLowerCase();

            switch (option) {
                case "search":
                        String word = parts[1].trim();
                        System.out.println(trie.search(word));
                    break;
                case "autocomplete":
                        String prefix = parts[1].trim();
                        trie.autoComplete(prefix);
                    
                    break;
                case "reverse":

                    String suffix = parts[1].trim();
                    trie.reverseAutoComplete(suffix);
  
                    break;
                case "full":
                        String[] fullParts = parts[1].trim().split("\\s+");
                            String fullPrefix = fullParts[0].trim();
                            String fullSuffix = fullParts[1].trim();
                            trie.fullAutoComplete(fullPrefix, fullSuffix);
                    break;
                case "topk":
                            int k = Integer.parseInt(parts[1].trim());
                            trie.findTopK(k);
                    break;
            }
            scanner.close();
            System.exit(0);
        }
    }
}
