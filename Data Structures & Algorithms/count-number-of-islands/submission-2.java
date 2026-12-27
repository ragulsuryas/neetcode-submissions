class Solution {
    public int numIslands(char[][] grid) {
        int islandCount = 0;
        int m=grid.length;
        int n=grid[0].length;
        boolean[][] visit = new boolean[m][n];
        for (int i=0; i<m; i++) {
            for (int j=0; j<n; j++) {
                if (!visit[i][j] && grid[i][j] == '1') {
                bfs(i, j, grid, visit);
                islandCount++;
                }
            }
        }
        return islandCount;
    }

    static void bfs(int row, int col, char[][] grid, boolean[][] visit) {
        int m=grid.length;
        int n=grid[0].length;
        Queue<int[]> q = new ArrayDeque<>();
        visit[row][col] = true;
        q.add(new int[]{row, col});
        int[] dr = new int[]{1, -1, 0, 0};
        int[] dc = new int[]{0, 0, -1, 1};
        while (!q.isEmpty()) {
            int[] ele = q.remove();
            int r = ele[0];
            int c = ele[1];
            for (int i=0; i<4; i++) {
                int nr = r + dr[i];
                int nc = c + dc[i];
                if (nr < 0 || nc < 0 ||nr >= m || nc >= n) continue;
                if (grid[nr][nc] == '1' && !visit[nr][nc]) {
                    visit[nr][nc] = true;
                    q.add(new int[]{nr, nc});
                }
            }
        }
        
    }
}
