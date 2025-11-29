//-----------------------------------------------------
// Title: HW4 Q2
// Author: Özgür Basık
// ID: 14662039292
// Section: 3
// Assignment: 4
//-----------------------------------------------------
import java.util.*;

public class Q2 {
    static class TrieNode {
//-----------------------------------------------------
// Description:
// insertMovie: Adds a movie title with its rating to the trie, updating max ratings along the path
// getBestRating: Returns the highest rating for a given prefix or -1 if the prefix is not found
// MovieTrie: Manages the trie structure for storing and querying movie titles with ratings
// TrieNode: Represents a trie node with children and the highest rating in its subtree
//-----------------------------------------------------
        Map<Character, TrieNode> children;
        int highestRating;

        TrieNode() {
            children = new HashMap<>();
            highestRating = -1;
        }
    }

    static class MovieTrie {
        TrieNode root;

        MovieTrie() {
            root = new TrieNode();
        }

        void insertMovie(String movieTitle, int rating) {
            for (int start = 0; start < movieTitle.length(); start++) {
                TrieNode currentNode = root;
                for (int end = start; end < movieTitle.length(); end++) {
                    char currentChar = movieTitle.charAt(end);  // Case-sensitive insertion
                    currentNode.children.putIfAbsent(currentChar, new TrieNode());
                    currentNode = currentNode.children.get(currentChar);
                    currentNode.highestRating = Math.max(currentNode.highestRating, rating);
                }
            }
        }

        int getBestRating(String prefix) {
            TrieNode currentNode = root;
            for (char character : prefix.toCharArray()) {  // Case-sensitive search
                if (!currentNode.children.containsKey(character)) {
                    return -1;
                }
                currentNode = currentNode.children.get(character);
            }
            return currentNode.highestRating;
        }
    }

    public static void main(String[] args) {

        //runTests();

        Scanner scanner = new Scanner(System.in);

        // Read number of movies and number of queries
        int numberOfMovies = scanner.nextInt();
        int numberOfQueries = scanner.nextInt();
        scanner.nextLine(); // Consume newline character

        // Initialize the trie and list for queries
        MovieTrie movieTrie = new MovieTrie();
        List<String> queryList = new ArrayList<>();

        // Insert movies and ratings into the trie
        for (int i = 0; i < numberOfMovies; i++) {
            String movieInput = scanner.nextLine();
            int lastSpaceIndex = movieInput.lastIndexOf(' ');
            String movieTitle = movieInput.substring(0, lastSpaceIndex);
            int rating = Integer.parseInt(movieInput.substring(lastSpaceIndex + 1));
            movieTrie.insertMovie(movieTitle, rating);
        }

        // Read the queries
        for (int i = 0; i < numberOfQueries; i++) {
            String query = scanner.nextLine();
            queryList.add(query);
        }

        // Process and output the best rating for each query
        for (String query : queryList) {
            int bestRating = movieTrie.getBestRating(query);
            System.out.println(bestRating);
        }

        scanner.close();

    }

    static void runTests() {
        testInsertAndQuery();
        testPrefixNotFound();
        testMultipleRatingsForSamePrefix();
        testEmptyTrie();
    }

    private static void testInsertAndQuery() {
        MovieTrie movieTrie = new MovieTrie();
        movieTrie.insertMovie("The Matrix", 9);
        movieTrie.insertMovie("The Martian", 8);
        movieTrie.insertMovie("Avatar", 7);

        assert movieTrie.getBestRating("The") == 9 : "Test Failed: Expected 9 for prefix 'The'";
        assert movieTrie.getBestRating("The Matrix") == 9 : "Test Failed: Expected 9 for prefix 'The Matrix'";
        assert movieTrie.getBestRating("Avatar") == 7 : "Test Failed: Expected 7 for prefix 'Avatar'";
        System.out.println("Test Insert and Query Passed");
    }

    private static void testPrefixNotFound() {
        MovieTrie movieTrie = new MovieTrie();
        movieTrie.insertMovie("Inception", 10);
        movieTrie.insertMovie("Interstellar", 9);

        assert movieTrie.getBestRating("Iron") == -1 : "Test Failed: Expected -1 for prefix 'Iron'";
        assert movieTrie.getBestRating("Int") == 10 : "Test Failed: Expected 10 for prefix 'Int'";
        System.out.println("Test Prefix Not Found Passed");
    }

    private static void testMultipleRatingsForSamePrefix() {
        MovieTrie movieTrie = new MovieTrie();
        movieTrie.insertMovie("Harry Potter", 8);
        movieTrie.insertMovie("Harry and the Hendersons", 7);
        movieTrie.insertMovie("Harry's Adventure", 9);

        assert movieTrie.getBestRating("Harry") == 9 : "Test Failed: Expected 9 for prefix 'Harry'";
        assert movieTrie.getBestRating("Harry P") == 8 : "Test Failed: Expected 8 for prefix 'Harry P'";
        System.out.println("Test Multiple Ratings for Same Prefix Passed");
    }

    private static void testEmptyTrie() {
        MovieTrie movieTrie = new MovieTrie();
        assert movieTrie.getBestRating("AnyPrefix") == -1 : "Test Failed: Expected -1 for prefix 'AnyPrefix'";
        System.out.println("Test Empty Trie Passed");
    }
}
