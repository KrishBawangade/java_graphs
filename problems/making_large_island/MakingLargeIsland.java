package problems.making_large_island;

import java.util.*;

public class MakingLargeIsland {
    public static int largestIsland(int[][] grid) {
        int n = grid.length;
        DisjointSetUnionBySize ds = new DisjointSetUnionBySize(n * n);

        int maxArea = 0;

        int[][] moves = { { 1, 0 }, { -1, 0 }, { 0, -1 }, { 0, 1 } };

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 0)
                    continue;

                int currSetNum = (i * n) + j;

                for (int[] move : moves) {
                    int nr = i + move[0];
                    int nc = j + move[1];

                    if (nr >= 0 && nr < n && nc >= 0 && nc < n) {
                        if (grid[nr][nc] == 1) {
                            int newSetNum = (nr * n) + nc;

                            if (ds.findUParent(currSetNum) != ds.findUParent(newSetNum)) {
                                ds.unionBySize(currSetNum, newSetNum);
                            }
                        }
                    }
                }

                int ultP = ds.findUParent(currSetNum);

                maxArea = Math.max(maxArea, ds.size.get(ultP));

            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1)
                    continue;

                Set<Integer> visitedUParents = new HashSet<>();

                int tempSize = 1;

                for (int[] move : moves) {
                    int nr = i + move[0];
                    int nc = j + move[1];

                    if (nr >= 0 && nr < n && nc >= 0 && nc < n) {
                        if (grid[nr][nc] == 1) {
                            int newSetNum = (nr * n) + nc;
                            int newUParent = ds.findUParent(newSetNum);

                            if (visitedUParents.add(newUParent)) {
                                int newSetSize = ds.size.get(newUParent);
                                tempSize += newSetSize;
                            }
                        }
                    }
                }

                maxArea = Math.max(maxArea, tempSize);
            }
        }

        return maxArea;
    }

    public static void main(String[] args) {

        int[][] grid = {
                { 1, 1, 0, 1, 1 },
                { 0, 0, 0, 0, 0 },
                { 1, 1, 0, 1, 1 },
                { 0, 0, 0, 0, 0 },
                { 0, 0, 0, 0, 0 }
        };

        System.out.println(largestIsland(grid));
    }
}
