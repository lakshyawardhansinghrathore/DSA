class Solution {
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        boolean containsF = false;
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(grid[i][j] == 1){
                    containsF = true;
                }
            }
        }

        if(containsF == false){
            return 0;
        }
        

        Queue<int[]> queue = new LinkedList<>();

        int fresh = 0;
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(grid[i][j] == 2){
                    queue.offer(new int[]{i,j});
                }
                if(grid[i][j] == 1){
                    fresh++;
                }
            }
        }

        int minutes = 0;
        while(!queue.isEmpty() && fresh > 0){
            int size = queue.size();

            for (int k = 0; k < size; k++) {

                int[] current = queue.poll();

                int i = current[0];
                int j = current[1];

                
                if (i - 1 >= 0 && grid[i - 1][j] == 1) {
                    grid[i - 1][j] = 2;
                    fresh--;
                    queue.offer(new int[]{i - 1, j});
                }

                
                if (i + 1 < n && grid[i + 1][j] == 1) {
                    grid[i + 1][j] = 2;
                    fresh--;
                    queue.offer(new int[]{i + 1, j});
                }

                
                if (j - 1 >= 0 && grid[i][j - 1] == 1) {
                    grid[i][j - 1] = 2;
                    fresh--;
                    queue.offer(new int[]{i, j - 1});
                }

                
                if (j + 1 < m && grid[i][j + 1] == 1) {
                    grid[i][j + 1] = 2;
                    fresh--;
                    queue.offer(new int[]{i, j + 1});
                }
            }
            minutes++;
        }
        if (fresh > 0) {
            return -1;
        }

        return minutes;
    }
}