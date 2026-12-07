class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int rows = grid.length, cols=grid[0].length;
        int area = 0;
        boolean[][] visit = new boolean[rows][cols];
        for (int i=0; i<rows; i++) {
            for (int j=0; j<cols; j++) {
                if (grid[i][j] == 1 && !visit[i][j]) {
                    int len = bfs(i, j, grid, visit);
                    area = Math.max(len, area);
                }
            }
        }
        return area;
    }

    static int bfs(int row, int col, int[][] grid, boolean[][] visit) {
        int rows = grid.length, cols=grid[0].length;
        int len = 1;

        Queue<int[]> q = new ArrayDeque<>();
        q.add(new int[]{row, col});
        visit[row][col] = true;

        int dr[] = new int[]{0, 0, 1, -1};
        int dc[] = new int[]{-1, 1, 0, 0};
        while (!q.isEmpty()) {
            int cel[] = q.remove();
            int r = cel[0];
            int c = cel[1];

            for (int i=0; i<4; i++) {
                int nr = r + dr[i];
                int nc = c + dc[i];

                if (nr<0 || nc<0 || nr>=rows || nc>=cols)
                    continue;
                if (grid[nr][nc] == 1 && !visit[nr][nc]) {
                    q.add(new int[]{nr, nc});
                    visit[nr][nc] = true;
                    len++;
                }
            }
        }
        return len;
    }
}
