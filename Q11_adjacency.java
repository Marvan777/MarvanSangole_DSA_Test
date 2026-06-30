import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class Q11_adjacency {
    public static void main(String[] args) {
        int vertices = 3;
        ArrayList<Integer>[] graph = new ArrayList[vertices];
        
        for (int i = 0; i < vertices; i++) {
            graph[i] = new ArrayList<>();
        }

        graph[0].add(1); graph[0].add(2);
        graph[1].add(0);
        graph[2].add(0);

        boolean[] visited = new boolean[vertices];
        Queue<Integer> queue = new LinkedList<>();

        visited[0] = true;
        queue.add(0);

        while (!queue.isEmpty()) {
            int current = queue.poll();
            System.out.print(current + " ");

            for (int neighbor : graph[current]) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.add(neighbor);
                }
            }
        }
    }
}