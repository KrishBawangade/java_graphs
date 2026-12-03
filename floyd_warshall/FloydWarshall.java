package floyd_warshall;

public class FloydWarshall {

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

    public static void main(String[] args){
        int n = 5;
        int[][] adjacencyMatrix = {
            {0, 6, 2, 4, Integer.MAX_VALUE},
            {Integer.MAX_VALUE, 0, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE},
            {Integer.MAX_VALUE, 3, 0, Integer.MAX_VALUE, 1},
            {Integer.MAX_VALUE, 1, Integer.MAX_VALUE, 0, Integer.MAX_VALUE},
            {Integer.MAX_VALUE, 1, Integer.MAX_VALUE, Integer.MAX_VALUE, 0}
        };

        findAllPairShortestPath(adjacencyMatrix, n);

        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                System.out.print(adjacencyMatrix[i][j] + " ");
            }
            System.out.println();
        }
    }
}
