class Solution {
    public int numIslands(char[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        boolean[][] visited = new boolean[rows][cols];
        int islands = 0;

        for (int i=0; i<rows; i++) {
            for (int j=0; j<cols; j++) {
                if (grid[i][j] == '1' && !visited[i][j]) {
                    bfs(i, j, visited, grid);
                    islands++;
                }
            }
        }
        return islands;
    }

    static void bfs(int row, int col, boolean[][] visited, char[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        Queue<int[]> q = new ArrayDeque<>();
        q.add(new int[]{row, col});
        visited[row][col] = true;

        int[] dr = new int[]{0, 0, 1, -1};
        int[] dc = new int[]{-1, 1, 0, 0};

        while (!q.isEmpty()) {
            int[] cel = q.remove();
            int r = cel[0];
            int c = cel[1];

            for (int i=0; i<4; i++) {
                int nr = r + dr[i];
                int nc = c + dc[i];

                if (nr<0 || nc<0 || nr>=rows || nc>=cols) 
                    continue;
                
                if (grid[nr][nc] == '1' && !visited[nr][nc]) {
                    q.add(new int[]{nr, nc});
                    visited[nr][nc] = true;
                }
            }
        }
    }
}
