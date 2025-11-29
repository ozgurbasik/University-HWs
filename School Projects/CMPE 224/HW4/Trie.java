//-----------------------------------------------------
// Title: Trie class
// Author: Özgür Basık
// ID: 14662039292
// Section: 2
// Assignment: 4
// Description: implements a prefix tree data structure with methods
//-----------------------------------------------------

import java.util.*;
import java.util.stream.Collectors;

public class Trie {
    public class TrieNode {
        Map<Character, TrieNode> children;
        boolean isEndOfWord;
        int frequency;  // To track the frequency of words

        TrieNode() {
            children = new HashMap<>();
            isEndOfWord = false;
            frequency = 0;
        }
    }

    private TrieNode root;
    private Map<String, Integer> wordCount;

    public Trie() {
        root = new TrieNode();
        wordCount = new HashMap<>();
    }

    // Function to insert a word into the trie
    public void insert(String word) {
        TrieNode node = root;
        for (char ch : word.toLowerCase().toCharArray()) {
            node.children.putIfAbsent(ch, new TrieNode());
            node = node.children.get(ch);
        }
        node.isEndOfWord = true;
        node.frequency++;
        wordCount.put(word.toLowerCase(), node.frequency);
    }

    // Function to search a word in the trie
    public boolean search(String word) {
        TrieNode node = root;
        for (char ch : word.toLowerCase().toCharArray()) {
            if (!node.children.containsKey(ch)) {
                return false;
            }
            node = node.children.get(ch);
        }
        return node.isEndOfWord;
    }

    // Helper function for autoComplete
    private void autoCompleteHelper(TrieNode node, String prefix, List<String> results) {
        if (node.isEndOfWord) {
            results.add(prefix);
        }
        for (char ch : node.children.keySet()) {
            autoCompleteHelper(node.children.get(ch), prefix + ch, results);
        }
    }

    // Function to auto-complete words with a given prefix
    public void autoComplete(String prefix) {
        TrieNode node = root;
        for (char ch : prefix.toLowerCase().toCharArray()) {
            if (!node.children.containsKey(ch)) {
                System.out.println("No words");
                return;
            }
            node = node.children.get(ch);
        }
        List<String> results = new ArrayList<>();
        autoCompleteHelper(node, prefix, results);
        Collections.sort(results);
        results.forEach(System.out::println);
    }

    // Function to reverse-auto-complete words with a given suffix
    public void reverseAutoComplete(String suffix) {
        List<String> results = new ArrayList<>();
        for (String word : wordCount.keySet()) {
            if (word.endsWith(suffix.toLowerCase())) {
                results.add(word);
            }
        }
        Collections.sort(results);
        results.forEach(System.out::println);
    }

    // Function to find words with a given prefix and suffix
    public void fullAutoComplete(String prefix, String suffix) {
        TrieNode node = root;
        for (char ch : prefix.toLowerCase().toCharArray()) {
            if (!node.children.containsKey(ch)) {
                System.out.println("No words");
                return;
            }
            node = node.children.get(ch);
        }
        List<String> results = new ArrayList<>();
        autoCompleteHelper(node, prefix, results);
        List<String> filteredResults = results.stream()
                .filter(word -> word.endsWith(suffix.toLowerCase()))
                .collect(Collectors.toList());
        Collections.sort(filteredResults);
        filteredResults.forEach(System.out::println);
    }

    // Function to find top k words with most occurrences
    public void findTopK(int k) {
        List<Map.Entry<String, Integer>> sortedWords = wordCount.entrySet().stream()
                .sorted((e1, e2) -> {
                    int freqComparison = e2.getValue().compareTo(e1.getValue());
                    if (freqComparison == 0) {
                        return e1.getKey().compareTo(e2.getKey());
                    }
                    return freqComparison;
                })
                .limit(k)
                .collect(Collectors.toList());
    
        List<String> topKWords = sortedWords.stream()
                                             .map(Map.Entry::getKey)
                                             .collect(Collectors.toList());
    
        Collections.reverse(topKWords);
    
        String result = String.join(", ", topKWords);
        System.out.println(result);
    }
    
}
