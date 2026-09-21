// Leetocde -> 4 Directions
class Solution {
    public int numIslands(char[][] grid) {
        int count = 0;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {

                if (dfs(grid, i, j)) {
                    count++;
                }
            }
        }

        return count;
    }

    public boolean dfs(char[][] grid, int r, int c) {

        if (r < 0 || r >= grid.length ||
            c < 0 || c >= grid[0].length) {
            return false;
        }

        if (grid[r][c] != '1') {
            return false;
        }

        grid[r][c] = '0';

        
        dfs(grid, r - 1, c); 
        dfs(grid, r + 1, c);  
        dfs(grid, r, c - 1); 
        dfs(grid, r, c + 1); 

        return true;
    }
}


// GFG -> 8 Directions -> diagonals + 4 direction
class Solution {
    public int countIslands(char[][] grid) {
        // Code here
        int count = 0;
        for(int i = 0; i < grid.length; i++){
            for(int j =  0; j < grid[0].length; j++){
                if(dfs(grid, i , j)) count++;
            }
        }
        return count;
    }
    public boolean dfs(char[][] grid, int r, int c) {
        if (r < 0 || r >= grid.length ||
            c < 0 || c >= grid[0].length) {
            return false;
        }

        if (grid[r][c] != 'L') {
            return false;
        }

        grid[r][c] = '#';

        dfs(grid, r - 1, c - 1);
        dfs(grid, r - 1, c);
        dfs(grid, r - 1, c + 1);

        dfs(grid, r, c - 1);
        dfs(grid, r, c + 1);

        dfs(grid, r + 1, c - 1);
        dfs(grid, r + 1, c);
        dfs(grid, r + 1, c + 1);

        return true;
    }
}