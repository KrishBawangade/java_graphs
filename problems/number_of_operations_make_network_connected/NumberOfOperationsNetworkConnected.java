package problems.number_of_operations_make_network_connected;

public class NumberOfOperationsNetworkConnected {

    public static int makeConnected(int n, int[][] connections) {
        int extra = 0;
        int components = n;

        DisjointSetUnionByRank ds = new DisjointSetUnionByRank(n);

        for (int[] connection : connections) {
            int u = connection[0];
            int v = connection[1];

            if (ds.findUParent(u) != ds.findUParent(v)) {
                ds.unionByRank(u, v);
                components--;
            } else {
                extra++;
            }
        }

        if (extra >= components - 1) {
            return components - 1;
        }

        return -1;
    }

    public static void main(String[] args) {
        int n = 6;

        int[][] connections = { { 0, 1 }, { 0, 2 }, { 0, 3 }, { 1, 2 }, { 1, 3 } };

        System.out.println(makeConnected(n, connections));
    }
}
