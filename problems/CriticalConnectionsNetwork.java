package problems;

import java.util.*;

public class CriticalConnectionsNetwork {
    public static List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
        List<List<Integer>> criticalConnectionList = new ArrayList<>();

        List<List<Integer>> adj = new ArrayList<>();

        boolean[] visited = new boolean[n];

        int[] time = new int[n];
        int[] lowTime = new int[n];

        for(int i=0; i<n; i++){
            adj.add(new ArrayList<>());
        }

        // create adjacency list
        for(List<Integer> connection: connections){
            int n1 = connection.get(0);
            int n2 = connection.get(1);

            adj.get(n1).add(n2);
            adj.get(n2).add(n1);
        }

        dfs(adj, visited, time, lowTime, criticalConnectionList, 0, -1, 0);

        return criticalConnectionList;
    }

    private static int dfs(List<List<Integer>> adj, boolean[] visited, int[] time, int[] lowTime, List<List<Integer>> criticalConnectionList, int step, int parent, int node){
        visited[node] = true;
        time[node] = step;

        int low = time[node];

        for(int adjNode: adj.get(node)){
            if(adjNode == parent) continue;

            if(!visited[adjNode]){
                low = Math.min(low, dfs(adj, visited, time, lowTime, criticalConnectionList, step+1, node, adjNode));

                if(lowTime[adjNode] > time[node]){
                    criticalConnectionList.add(new ArrayList<>(Arrays.asList(node, adjNode)));
                }
                
            }else{
                low = Math.min(low, time[adjNode]);
            }

        }

        return lowTime[node] = low;
    }

    public static void main(String[] args){
        int n = 4;
        List<List<Integer>> connections = new ArrayList<>();

        for(int i=0; i<n; i++){
            connections.add(new ArrayList<>());
        }

        connections.get(0).addAll(new ArrayList<>(Arrays.asList(0,1)));
        connections.get(1).addAll(new ArrayList<>(Arrays.asList(1,2)));
        connections.get(2).addAll(new ArrayList<>(Arrays.asList(2,0)));
        connections.get(3).addAll(new ArrayList<>(Arrays.asList(1,3)));

        System.out.println(criticalConnections(n, connections));
    }
}
