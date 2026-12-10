package problems.most_stones_removed;

public class MostStonesRemoved {

    public static int removeStones(int[][] stones) {

        int n = stones.length;

        DisjointSetUnionBySize ds = new DisjointSetUnionBySize(n);

        int components = n;

        for (int i = 0; i < n; i++) {
            int r1 = stones[i][0];
            int c1 = stones[i][1];

            for (int j = i + 1; j < n; j++) {
                int r2 = stones[j][0];
                int c2 = stones[j][1];

                if(r1 == r2 || c1 == c2){

                    if(ds.findUParent(i) != ds.findUParent(j)){
                        ds.unionBySize(i, j);
                        components--;
                    }
                    
                }
            }
        }


        return n - components;
    }

    public static void main(String[] args) {
        int[][] stones = { { 0, 0 }, { 0, 1 }, { 1, 0 }, { 1, 2 }, { 2, 1 }, { 2, 2 } };

        System.out.println(removeStones(stones));
    }
}
