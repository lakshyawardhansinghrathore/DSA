public class ReplaceOwithX {

    public static void fill(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        // Left and right boundaries
        for (int i = 0; i < m; i++) {
            dfs(grid, i, 0);
            dfs(grid, i, n - 1);
        }

        // Top and bottom boundaries
        for (int j = 0; j < n; j++) {
            dfs(grid, 0, j);
            dfs(grid, m - 1, j);
        }

        // Replace surrounded O with X
        // Restore boundary-connected O
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 'O') {
                    grid[i][j] = 'X';
                } else if (grid[i][j] == '#') {
                    grid[i][j] = 'O';
                }
            }
        }
    }

    public static void dfs(char[][] grid, int r, int c) {

        // Boundary check
        if (r < 0 || r >= grid.length ||
            c < 0 || c >= grid[0].length) {
            return;
        }

        // Only visit O
        if (grid[r][c] != 'O') {
            return;
        }

        // Mark as safe
        grid[r][c] = '#';

        dfs(grid, r + 1, c); // down
        dfs(grid, r - 1, c); // up
        dfs(grid, r, c + 1); // right
        dfs(grid, r, c - 1); // left
    }
}