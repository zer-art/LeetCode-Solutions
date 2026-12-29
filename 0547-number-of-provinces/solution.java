class Solution {
    private boolean[] isVisited  ;
    public int findCircleNum(int[][] isConnected) {
        if( isConnected == null || isConnected.length == 0 || isConnected[0].length == 0) return 0 ; 

        int provinces = 0 ; 
        isVisited = new boolean[isConnected.length] ; 
        for ( int i = 0 ; i < isConnected.length ; i ++ ){ 
            if (isVisited[i] == false){ 
                provinces ++ ; 
                dfs(isConnected , i  ) ; 
            } 
        }
        return provinces ; 
    }

    private void dfs(int[][] isConnected , int row ){ 
        isVisited[row] = true ; 
        for ( int j = 0 ; j < isConnected[0].length ; j++ ){ 
            if (isConnected[row][j] == 1 && isVisited[j] == false) { 
                dfs(isConnected , j  ) ; 
            }
        }
    }
}
