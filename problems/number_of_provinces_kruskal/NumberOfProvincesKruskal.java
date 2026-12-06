package problems.number_of_provinces_kruskal;

import disjoint_set.DisjointSetUnionByRank;

public class NumberOfProvincesKruskal {
    public static int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        int provinces = n;

        DisjointSetUnionByRank ds = new DisjointSetUnionByRank(n);

        for(int i=0; i<n; i++){
            for(int j=i+1; j<n; j++){

                if(isConnected[i][j] == 1 && ds.findUParent(i) != ds.findUParent(j)){
                    ds.unionByRank(i, j);
                    provinces--;
                }
            }
        }

        return provinces;
    }

    public static void main(String[] args) {
        int[][] isConnected = {
                { 1, 0, 0 },
                { 0, 1, 0 },
                { 0, 0, 1 } };

        System.out.println(findCircleNum(isConnected));
    }
}
