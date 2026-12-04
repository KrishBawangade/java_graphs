package prims;

import java.util.*;

public class Prims {

    private static class Node{
        int w;
        int val;
        int parent;


        Node(int w, int val, int parent){
            this.w = w;
            this.val = val;
            this.parent = parent;
        }
    }

    public static int findMSTSum(int n, ArrayList<ArrayList<Node>> adj){
        int sum = 0;
        
        boolean[] visited = new boolean[n];

        PriorityQueue<Node> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.w, b.w));

        pq.add(new Node(0, 0, -1));

        int edges = 0;

        while(!pq.isEmpty() && edges!= n-1){
            Node node = pq.poll();
            
            if(visited[node.val]){
                continue;
            }
            
            visited[node.val] = true;
            sum+= node.w;

            if(node.parent != -1){
                edges++;
            }

            for(Node adjNode: adj.get(node.val)){
                if(!visited[adjNode.val]){
                    pq.add(adjNode);
                }
            }
        }

        return sum;
    }

    public static void main(String[] args){
        int nodes = 5;
        ArrayList<ArrayList<Node>> adj = new ArrayList<>();

        for(int i=0; i<nodes; i++){
            adj.add(new ArrayList<>());
        }

        adj.get(0).addAll(new ArrayList<>(Arrays.asList(new Node(2,1,0),new Node(6,3,0))));
        adj.get(1).addAll(new ArrayList<>(Arrays.asList(new Node(2,0,1),new Node(3,2,1),
        new Node(8, 3,1),new Node(5, 4,1))));
        adj.get(2).addAll(new ArrayList<>(Arrays.asList(new Node(3,1, 2),new Node(7,4, 2))));
        adj.get(3).addAll(new ArrayList<>(Arrays.asList(new Node(6, 0, 3),new Node(8,1, 3))));
        adj.get(4).addAll(new ArrayList<>(Arrays.asList(new Node(5,1, 4),new Node(7, 2, 4))));

        System.out.println(findMSTSum(nodes, adj));
    }
}
