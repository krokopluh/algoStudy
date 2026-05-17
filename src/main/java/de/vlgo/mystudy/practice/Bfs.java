package de.vlgo.mystudy.practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class Bfs {

    public static LinkedHashSet<Integer> bfs(Map<Integer, List<Integer>> graph, Integer start) {

        return new LinkedHashSet<>();
    }

    public static void testBfs() {
        System.out.println("Running BFS tests...");

        // Case 1: Regular graph (Tree structure)
        Map<Integer, List<Integer>> graph1 = new HashMap<>();
        graph1.put(1, Arrays.asList(2, 3));
        graph1.put(2, Arrays.asList(4, 5));
        graph1.put(3, Arrays.asList(6));
        graph1.put(4, Collections.emptyList());
        graph1.put(5, Collections.emptyList());
        graph1.put(6, Collections.emptyList());
        verify("Case 1: Regular graph", bfs(graph1, 1), Arrays.asList(1, 2, 3, 4, 5, 6));

        // Case 2: Graph with cycles
        Map<Integer, List<Integer>> graph2 = new HashMap<>();
        graph2.put(1, Arrays.asList(2));
        graph2.put(2, Arrays.asList(3));
        graph2.put(3, Arrays.asList(1, 4));
        graph2.put(4, Collections.emptyList());
        verify("Case 2: Graph with cycles", bfs(graph2, 1), Arrays.asList(1, 2, 3, 4));

        // Case 3: Disconnected graph (from start node perspective)
        Map<Integer, List<Integer>> graph3 = new HashMap<>();
        graph3.put(1, Arrays.asList(2));
        graph3.put(2, Collections.emptyList());
        graph3.put(3, Arrays.asList(4));
        graph3.put(4, Collections.emptyList());
        verify("Case 3: Disconnected graph", bfs(graph3, 1), Arrays.asList(1, 2));

        // Case 4: Self-loops
        Map<Integer, List<Integer>> graph4 = new HashMap<>();
        graph4.put(1, Arrays.asList(1, 2));
        graph4.put(2, Arrays.asList(2));
        verify("Case 4: Self-loops", bfs(graph4, 1), Arrays.asList(1, 2));

        // Case 5: Start node not in graph
        Map<Integer, List<Integer>> graph5 = new HashMap<>();
        graph5.put(1, Arrays.asList(2));
        verify("Case 5: Start node not in graph", bfs(graph5, 3), Collections.emptyList());

        // Case 6: Null graph
        verify("Case 6: Null graph", bfs(null, 1), Collections.emptyList());

        // Case 7: Single node
        Map<Integer, List<Integer>> graph7 = new HashMap<>();
        graph7.put(1, Collections.emptyList());
        verify("Case 7: Single node", bfs(graph7, 1), Arrays.asList(1));

        System.out.println("All tests completed.");
    }

    private static void verify(String testName, Set<Integer> actual, List<Integer> expected) {
        List<Integer> actualList = new LinkedList<>(actual);
        if (actualList.equals(expected)) {
            System.out.println("[PASS] " + testName);
        } else {
            System.out.println("[FAIL] " + testName + ". Expected: " + expected + ", Actual: " + actualList);
        }
    }

    public static void main(String[] args) {
        testBfs();
    }
}
