package problems.number_of_islands2;

import java.util.*;

public class NumberOfIslands2 {

    public static List<Integer> findNumberOfIslands(int n, int m, int[][] lands){
        List<Integer> islands = new ArrayList<>();

        DisjointSetUnionByRank ds = new DisjointSetUnionByRank(n * m);

        int[][] matrix = new int[n][m];

        int prevIslands = 0;

        for(int[] land: lands){
            int i=land[0];
            int j=land[1];

            if(prevIslands == 0){
                matrix[i][j] = 1;
                prevIslands++;
                islands.add(prevIslands);
                continue;
            }

            if(matrix[i][j] == 1){
                islands.add(prevIslands);
                continue;
            }

            prevIslands++;
            matrix[i][j] = 1;

            int currSetNum = (i*m)+j;

            int[][] moves = {{1,0}, {-1,0}, {0, -1}, {0, 1}};

            for(int[] move: moves){
                int nr = i+move[0];
                int nc = j+move[1];

                if(nr>=0 && nr<n && nc>=0 && nc<m){
                    if(matrix[nr][nc] == 1){
                        int newSetNum = (nr*m)+nc;

                        if(ds.findUParent(currSetNum) != ds.findUParent(newSetNum)){
                            ds.unionByRank(currSetNum, newSetNum);
                            prevIslands--;
                        }
                    }
                }
            }

            islands.add(prevIslands);
        }

        return islands;
    }
    public static void main(String[] args) {
        int n = 4;
        int m = 5;

        int[][] lands = { { 0, 0 }, { 0, 0 }, { 1, 1 }, { 1, 0 }, { 0, 1 }, { 0, 3 }, { 1, 3 }, { 0, 4 },
                { 3, 2 }, { 2, 2 }, { 1, 2 }, { 0, 2 }
        };

        System.out.println(findNumberOfIslands(n, m, lands));
    }
}
