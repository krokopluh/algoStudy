package de.vlgo.mystudy.basics;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Bfs {

    public static LinkedHashSet<Integer> bfs(Map<Integer, List<Integer>> graph, Integer start) {

        if (graph == null || !graph.containsKey(start)) {
            return new LinkedHashSet<>();
        }

        LinkedHashSet<Integer> visited = new LinkedHashSet<Integer>();
        Queue<Integer> queue = new LinkedList<Integer>();

        queue.add(start);

        while (!queue.isEmpty()) {
            var e = queue.poll();
            if (!visited.contains(e)) {
                visited.add(e);
                List<Integer> neighbors = graph.get(e);
                if (neighbors != null) {
                    queue.addAll(neighbors);
                }
            }
        }

        return visited;
    }


    public static void main(String[] args) {

        Map<Integer, List<Integer>> graph = new HashMap<>();
        graph.put(1, Arrays.asList(2, 3));
        graph.put(2, Arrays.asList(4, 5));
        graph.put(3, Arrays.asList(6));
        graph.put(4, Collections.emptyList());
        graph.put(5, Collections.emptyList());
        graph.put(6, Collections.emptyList());

        System.out.printf(bfs(graph, 1).toString());
    }
}