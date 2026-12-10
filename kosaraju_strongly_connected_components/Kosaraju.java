package kosaraju_strongly_connected_components;

import java.util.*;

public class Kosaraju {

    public static List<List<Integer>> findSCC(int v, List<List<Integer>> adj){
        List<List<Integer>> sccList = new ArrayList<>();

        Stack<Integer> stack = new Stack<>();

        boolean[] visited = new boolean[v];

        List<List<Integer>> reversedAdj = new ArrayList<>();

        for(int i=0; i<v; i++){
            reversedAdj.add(new ArrayList<>());
        }

        // sort in descending order according to finishing time
        for(int i=0; i<v; i++){
            if(visited[i]) continue;

            dfs(stack, visited, adj, i);
        }

        // reverse the graph
        for(int i=0; i<v; i++){
            for(int adjNode: adj.get(i)){
                reversedAdj.get(adjNode).add(i);
            }
        }

        Arrays.fill(visited, false);

        // perform dfs
        while(!stack.isEmpty()){
            int node = stack.pop();

            if(visited[node]) continue;

            List<Integer> scc = new ArrayList<>();

            dfs(visited, reversedAdj, scc, node);

            sccList.add(scc);
        }

        return sccList;
    }

    private static void dfs(boolean[] visited, List<List<Integer>> adj, List<Integer> scc, int node){

        visited[node] = true;
        scc.add(node);

        for(int adjNode: adj.get(node)){
            if(visited[adjNode]) continue;

            dfs(visited, adj, scc, adjNode);
        }
    }

    private static void dfs(Stack<Integer> stack, boolean[] visited, List<List<Integer>> adj, int node){

        visited[node] = true;

        for(int adjNode: adj.get(node)){

            if(visited[adjNode]) continue;

            dfs(stack, visited, adj, adjNode);
        }

        stack.push(node);
    }

    public static void main(String[] args){
        int v = 8;

        List<List<Integer>> adj = new ArrayList<>();

        for(int i=0; i<v; i++){
            adj.add(new ArrayList<>());
        }

        adj.get(0).addAll(new ArrayList<>(Arrays.asList(1)));
        adj.get(1).addAll(new ArrayList<>(Arrays.asList(2)));
        adj.get(2).addAll(new ArrayList<>(Arrays.asList(0,3)));
        adj.get(3).addAll(new ArrayList<>(Arrays.asList(4)));
        adj.get(4).addAll(new ArrayList<>(Arrays.asList(5,7)));
        adj.get(5).addAll(new ArrayList<>(Arrays.asList(6)));
        adj.get(6).addAll(new ArrayList<>(Arrays.asList(4,7)));
        adj.get(7).addAll(new ArrayList<>(Arrays.asList()));

        System.out.println(findSCC(v, adj));
    }
}
