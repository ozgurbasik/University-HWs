//-----------------------------------------------------
// Title: FileReader class
// Author: Özgür Basık
// ID: 14662039292
// Section: 2
// Assignment: 4
// Description: reading text from a file and inserting each word into a Trie data structure
//-----------------------------------------------------

import java.io.BufferedReader;
import java.io.IOException;

public class FileReader {

    public void readFileAndInsertIntoTrie(String fileName, Trie trie) {
        try (BufferedReader br = new BufferedReader(new java.io.FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] words = line.split("\\W+");
                for (String word : words) {
                    if (!word.isEmpty()) {
                        trie.insert(word);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("An error occurred while reading the file.");
            e.printStackTrace();
        }
    }
}
