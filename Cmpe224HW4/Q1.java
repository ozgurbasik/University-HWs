//-----------------------------------------------------
// Title: HW4 Q1
// Author: Özgür Basık
// ID: 14662039292
// Section: 3
// Assignment: 4
//-----------------------------------------------------


import java.util.*;

public class Q1 {
    static class Node {
//-----------------------------------------------------
// Description: 
// buildFromConnections: Constructs the tree from node connections and creates missing nodes.
// generateWords: Recursively generates words from the tree by traversing from root to leaves.
// calculateSimplifiedSize: Simplifies words by removing a character and rebuilds the tree, returning the number of unique nodes.
//-----------------------------------------------------
        Map<Character, Node> children;
        int id;

        Node(int id) {
            this.children = new HashMap<>();
            this.id = id;
        }
    }

    static class Edge {
        int from;
        int to;
        char letter;

        Edge(int from, int to, char letter) {
            this.from = from;
            this.to = to;
            this.letter = letter;
        }
    }

    static class Venom {
        Node root;
        List<String> words;
        Map<Integer, Node> nodesById;

        Venom() {
            root = new Node(1);
            words = new ArrayList<>();
            nodesById = new HashMap<>();
            nodesById.put(1, root);
        }

        void buildFromEdges(List<Edge> edges) {
            for (Edge edge : edges) {
                if (!nodesById.containsKey(edge.from)) {
                    nodesById.put(edge.from, new Node(edge.from));
                }
                if (!nodesById.containsKey(edge.to)) {
                    nodesById.put(edge.to, new Node(edge.to));
                }
                Node fromNode = nodesById.get(edge.from);
                Node toNode = nodesById.get(edge.to);
                fromNode.children.put(edge.letter, toNode);
            }
            reconstructWords(root, new StringBuilder());
        }

        void reconstructWords(Node node, StringBuilder current) {
            if (node.children.isEmpty()) {
                words.add(current.toString());
                return;
            }
            for (Map.Entry<Character, Node> entry : node.children.entrySet()) {
                current.append(entry.getKey());
                reconstructWords(entry.getValue(), current);
                current.setLength(current.length() - 1);
            }
        }

        int getSimplifiedSize(int i) {
            Set<String> simplifiedWords = new HashSet<>();
            for (String word : words) {
                if (word.length() >= i) {
                    StringBuilder sb = new StringBuilder(word);
                    sb.deleteCharAt(i - 1);
                    simplifiedWords.add(sb.toString());
                } else {
                    simplifiedWords.add(word);
                }
            }

            Venom simplified = new Venom();
            for (String word : simplifiedWords) {
                Node current = simplified.root;
                for (char c : word.toCharArray()) {
                    if (!current.children.containsKey(c)) {
                        Node newNode = new Node(simplified.nodesById.size() + 1);
                        simplified.nodesById.put(newNode.id, newNode);
                        current.children.put(c, newNode);
                    }
                    current = current.children.get(c);
                }
            }
            return simplified.nodesById.size();
        }
    }

    public static void main(String[] args) {
        //runTests();

        Scanner scanner = new Scanner(System.in);
        int s = scanner.nextInt();
        List<Edge> edges = new ArrayList<>();

        for (int i = 0; i < s - 1; i++) {
            int n = scanner.nextInt();
            int m = scanner.nextInt();
            char z = scanner.next().charAt(0);
            edges.add(new Edge(n, m, z));
        }

        Venom venom = new Venom();
        venom.buildFromEdges(edges);

        int minSize = Integer.MAX_VALUE;
        int bestI = 1;

        for (int i = 1; i <= 26; i++) {
            boolean hasWordLongEnough = false;
            for (String word : venom.words) {
                if (word.length() >= i) {
                    hasWordLongEnough = true;
                    break;
                }
            }
            if (!hasWordLongEnough) continue;

            int size = venom.getSimplifiedSize(i);
            if (size < minSize) {
                minSize = size;
                bestI = i;
            }
        }

        System.out.println(minSize);
        System.out.println(bestI);

        scanner.close();

    }

    static void runTests() {
        testBasicTree();
        testSingleNode();
        testMultipleBranches();
        testEmptyTree();
    }

    private static void testBasicTree() {
        List<Edge> edges = Arrays.asList(
            new Edge(1, 2, 'a'),
            new Edge(2, 3, 'b'),
            new Edge(3, 4, 'c')
        );

        Venom venom = new Venom();
        venom.buildFromEdges(edges);

        int size = venom.getSimplifiedSize(2);
        assert size == 4 : "Test Failed: Expected 4, got " + size;
        System.out.println("Test Basic Tree Passed");
    }

    private static void testSingleNode() {
        List<Edge> edges = Arrays.asList();

        Venom venom = new Venom();
        venom.buildFromEdges(edges);

        int size = venom.getSimplifiedSize(1);
        assert size == 1 : "Test Failed: Expected 1, got " + size;
        System.out.println("Test Single Node Passed");
    }

    private static void testMultipleBranches() {
        List<Edge> edges = Arrays.asList(
            new Edge(1, 2, 'a'),
            new Edge(1, 3, 'b'),
            new Edge(2, 4, 'c'),
            new Edge(3, 5, 'd')
        );

        Venom venom = new Venom();
        venom.buildFromEdges(edges);

        int size = venom.getSimplifiedSize(2);
        assert size == 5 : "Test Failed: Expected 5, got " + size;
        System.out.println("Test Multiple Branches Passed");
    }

    private static void testEmptyTree() {
        List<Edge> edges = new ArrayList<>();

        Venom venom = new Venom();
        venom.buildFromEdges(edges);

        int size = venom.getSimplifiedSize(1);
        assert size == 1 : "Test Failed: Expected 1, got " + size;
        System.out.println("Test Empty Tree Passed");
    }
}
