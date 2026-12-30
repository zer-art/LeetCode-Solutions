class Solution {
    private record Cord (int row , int col ){}
    public int orangesRotting(int[][] grid) {
        if( grid == null ||  grid.length == 0 || grid[0].length == 0 ) return 0 ; 

        int fresh  = 0 ; 
        int minutes = 0 ; 

        Queue<Cord> q = new ArrayDeque<>() ; 

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        int rows = grid.length ; 
        int cols =  grid[0].length ; 

        for (int r  = 0 ; r < rows ; r ++ ) { 
            for  ( int c = 0 ; c < cols ; c ++ ){ 
                if (grid[r][c] == 1) { 
                    fresh ++ ; 
                } else if (grid[r][c] == 2){ 
                    q.offer(new Cord(r,c)) ; 
                }
            }
        }

        if (fresh == 0 ) return 0 ; 

        while (!q.isEmpty()){ 
            
            int len = q.size() ; 
            for ( int i = 0 ; i < len ; i++ ){ 
                Cord val =q.poll() ;
                int row = val.row() ; 
                int col = val.col() ; 
                for (int d = 0; d < 4; d++) {
                    int nr = row + dr[d];
                    int nc = col + dc[d];
                    if ( nr < rows && nr >= 0 && nc < cols && nc >= 0 ){ 
                        if (grid[nr][nc] == 1){ 
                            grid[nr][nc] = 2 ; 
                            fresh -- ; 
                            q.offer(new Cord(nr,nc)) ; 
                        }
                    }
                }
            }
            minutes++ ; 
        }

        
        if (fresh != 0 ) return -1  ; 
        return minutes -1 ; 
    }
}
