class Solution {
    public void islandsAndTreasure(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        List<int[]> trs = new ArrayList<>();
        for (int i=0; i<m; i++) {
            for (int j=0; j<n; j++) {
                if (grid[i][j] == 0) {
                    trs.add(new int[]{i, j});
                }
            }
        }
        bfs(trs, grid);
    }

    static void bfs(List<int[]> tres, int[][] grid) {
        int m = grid.length, n = grid[0].length;
        
        Queue<int[]> q = new ArrayDeque<>();
        for (int i=0; i<tres.size(); i++)
            q.add(new int[]{tres.get(i)[0], tres.get(i)[1], 0});

        int[] dr = new int[]{0, 0, -1, 1};
        int[] dc = new int[]{1, -1, 0, 0};

        while (!q.isEmpty()) {
            int sz = q.size();

            for (int j=0; j<sz; j++) {
                int[] cell = q.remove();
                int r = cell[0];
                int c = cell[1];
                int d = cell[2];

                for (int i=0; i<4; i++) {
                    int nr = r + dr[i];
                    int nc = c + dc[i];

                    if (nr >= m || nc >= n || nr < 0 || nc < 0) continue;
                    if (grid[nr][nc] == 2147483647) {
                        q.add(new int[]{nr, nc, d+1});
                        grid[nr][nc] = d+1;
                    }
                }
            }
        }
        return;
    }
}
