package problems;

import java.util.Arrays;

public class FindCitySmallestNeighbours {

    public static void findAllPairShortestPath(int[][] adjacencyMatrix, int n){
        for(int k=0; k<n; k++){
            for(int i=0; i<n; i++){
                for(int j=0; j<n; j++){
                    if(adjacencyMatrix[i][k] != Integer.MAX_VALUE && adjacencyMatrix[k][j] != Integer.MAX_VALUE){
                        adjacencyMatrix[i][j] = Math.min(adjacencyMatrix[i][j], adjacencyMatrix[i][k] + adjacencyMatrix[k][j]);
                    }
                }
            }
        }
    }

    public static int findTheCity(int n, int[][] edges, int distanceThreshold) {
        int[][] matrix = new int[n][n];

        for(int[] row: matrix){
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        for(int i=0; i<n; i++){
            matrix[i][i] = 0;
        }

        for(int[] edge: edges){
            int city1 = edge[0];
            int city2 = edge[1];
            int w = edge[2];

            matrix[city1][city2] = w;
            matrix[city2][city1] = w;
        }

        findAllPairShortestPath(matrix, n);
        

        int min = Integer.MAX_VALUE;
        int minCity = -1;

        for(int i=0; i<n; i++){
            int count = 0;

            for(int j=0; j<n; j++){
                if(i==j){
                    continue;
                }

                if(matrix[i][j]<=distanceThreshold){
                    count++;
                }
            }

            if(count<=min){
                minCity = i;
                min = count;
            }
        }

        return minCity;
    }
    public static void main(String[] args){
        int n = 4;
        int[][] edges = {{0,1,3}, {1,2,1}, {1,3,4}, {2,3,1}};
        int distanceThreshold = 4;

        System.out.println(findTheCity(n, edges, distanceThreshold));
    }
}
