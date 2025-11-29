//-----------------------------------------------------
// Title: Tester class
// Author: Özgür Basık
// ID: 14662039292
// Section: 2
// Assignment: 4
// Description: test scenarios to ensure the functionality and correctness of the methods implemented in the Trie class.
//-----------------------------------------------------

import java.util.Arrays;
import java.util.List;

public class Tester {

    public static void main(String[] args) {
        Trie trie = new Trie();
        FileReader fileReader = new FileReader();
        String testFileName = "input2.txt";

        // Read from file and populate the trie
        fileReader.readFileAndInsertIntoTrie(testFileName, trie);

        // Test cases
        testSearch(trie);
        testAutoComplete(trie);
        testReverseAutoComplete(trie);
        testFullAutoComplete(trie);
        testFindTopK(trie);
    }

    private static void testSearch(Trie trie) {
        List<String> wordsToSearch = Arrays.asList("apple", "banana", "grape", "orange", "pineapple", "cherry", "mango", "watermelon", "coconut", "kiwi", "lemon", "lime", "strawberry", "peach", "grapefruit");
        System.out.println("Testing Search:");
        for (String word : wordsToSearch) {
            System.out.println("Search " + word + ": " + trie.search(word));
        }
        System.out.println();
    }

    private static void testAutoComplete(Trie trie) {
        List<String> prefixes = Arrays.asList("a", "b", "gr", "pi", "ch", "o", "k", "wa", "co");
        System.out.println("Testing AutoComplete:");
        for (String prefix : prefixes) {
            System.out.println("AutoComplete " + prefix + ":");
            trie.autoComplete(prefix);
            System.out.println();
        }
    }

    private static void testReverseAutoComplete(Trie trie) {
        List<String> suffixes = Arrays.asList("e", "na", "ple", "rry", "pe", "it", "t", "nut", "onut");
        System.out.println("Testing Reverse AutoComplete:");
        for (String suffix : suffixes) {
            System.out.println("ReverseAutoComplete " + suffix + ":");
            trie.reverseAutoComplete(suffix);
            System.out.println();
        }
    }

    private static void testFullAutoComplete(Trie trie) {
        List<String[]> prefixSuffixPairs = Arrays.asList(
                new String[]{"a", "e"},
                new String[]{"b", "na"},
                new String[]{"pi", "ple"},
                new String[]{"gr", "pe"},
                new String[]{"ki", "wi"},
                new String[]{"le", "mon"},
                new String[]{"stra", "wberry"},
                new String[]{"gra", "fruit"},
                new String[]{"water", "melon"},
                new String[]{"co", "conut"}
        );
        System.out.println("Testing Full AutoComplete:");
        for (String[] pair : prefixSuffixPairs) {
            System.out.println("FullAutoComplete " + pair[0] + " " + pair[1] + ":");
            trie.fullAutoComplete(pair[0], pair[1]);
            System.out.println();
        }
    }

    private static void testFindTopK(Trie trie) {
        List<Integer> ks = Arrays.asList(1, 2, 3, 4, 5);
        System.out.println("Testing Find Top K:");
        for (int k : ks) {
            System.out.println("FindTopK " + k + ":");
            trie.findTopK(k);
            System.out.println();
        }
    }
}
