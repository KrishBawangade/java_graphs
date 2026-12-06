package kruskal;

import java.util.*;

public class Kruskal {

    private static class Edge {
        int u;
        int v;
        int wt;

        Edge(int u, int v, int wt) {
            this.u = u;
            this.v = v;
            this.wt = wt;
        }
    }

    public static int findMST(int nodes, ArrayList<Edge> edges) {
        int sum = 0;
        int count = 0;

        DisjointSetUnionByRank ds = new DisjointSetUnionByRank(nodes);

        edges.sort((a, b) -> Integer.compare(a.wt, b.wt));

        for (Edge edge : edges) {

            if (count == nodes - 1) {
                return sum;
            }

            int u = edge.u;
            int v = edge.v;
            int wt = edge.wt;

            if (ds.findUParent(u) != ds.findUParent(v)) {
                ds.unionByRank(u, v);
                sum += wt;
                count++;
            }
        }

        if (count != nodes - 1) {
            return -1; // MST does not exist
        }

        return sum;
    }

    public static void main(String[] args) {
        int nodes = 5;

        ArrayList<Edge> edges = new ArrayList<>();

        edges.add(new Edge(0, 3, 6));
        edges.add(new Edge(0, 1, 2));
        edges.add(new Edge(3, 1, 8));
        edges.add(new Edge(1, 2, 3));
        edges.add(new Edge(1, 4, 5));
        edges.add(new Edge(2, 4, 7));

        System.out.println(findMST(nodes, edges));
    }
}
