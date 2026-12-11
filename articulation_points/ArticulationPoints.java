package articulation_points;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArticulationPoints {
    public static List<Integer> findArticulationPoints(int n, List<List<Integer>> adj) {

        boolean[] visited = new boolean[n];

        int[] time = new int[n];
        int[] lowTime = new int[n];

        boolean[] articulation = new boolean[n];

        List<Integer> articulationPoints = new ArrayList<>();

        dfs(adj, visited, time, lowTime, articulation, 0, -1, 0);

        for (int i = 0; i < n; i++) {
            if (articulation[i])
                articulationPoints.add(i);
        }

        return articulationPoints;
    }

    private static int dfs(List<List<Integer>> adj, boolean[] visited, int[] time, int[] lowTime,
            boolean[] articulation, int step, int parent, int node) {
        visited[node] = true;
        time[node] = step;

        int low = time[node];

        int children = 0;

        for (int adjNode : adj.get(node)) {
            if (adjNode == parent)
                continue;

            if (!visited[adjNode]) {
                children++;

                low = Math.min(low, dfs(adj, visited, time, lowTime, articulation, step + 1, node, adjNode));

                if (parent != -1 && lowTime[adjNode] >= time[node]) {
                    articulation[node] = true;
                }

            } else {
                low = Math.min(low, time[adjNode]);
            }

        }

        // special case for root node
        if (parent == -1 && children > 1) {
            articulation[node] = true;
        }

        return lowTime[node] = low;
    }

    public static void main(String[] args) {
        int n = 7;

        List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        adj.get(0).addAll(Arrays.asList(1, 2));
        adj.get(1).addAll(Arrays.asList(0, 3, 4));
        adj.get(2).addAll(Arrays.asList(0, 5));
        adj.get(3).addAll(Arrays.asList(1, 4));
        adj.get(4).addAll(Arrays.asList(1, 3));
        adj.get(5).addAll(Arrays.asList(2, 6));
        adj.get(6).addAll(Arrays.asList(5));

        System.out.println(findArticulationPoints(n, adj));
    }
}
