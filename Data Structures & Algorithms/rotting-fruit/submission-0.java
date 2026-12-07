class Solution {
    public int orangesRotting(int[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        boolean[][] visit = new boolean[rows][cols];

        List<int[]> rotten = new ArrayList<>();
        for (int i=0; i<rows; i++) {
            for (int j=0; j<cols; j++) {
                if (grid[i][j] == 2) {
                    rotten.add(new int[]{i, j});
                }
            }
        }
        int result = bfs(rotten, grid, visit);
        for (int i=0; i<rows; i++) {
            for (int j=0; j<cols; j++) {
                if (!visit[i][j] && grid[i][j] == 1)
                    return -1;
            }
        }
        return result;
    }

    static int bfs(List<int[]> rotten, int[][] grid, boolean[][] visit) {
        int rows = grid.length, cols = grid[0].length;
        int min = 0;

        Queue<int[]> q = new ArrayDeque<>();
        for (int[] elem: rotten) {
            q.add(elem);
            visit[elem[0]][elem[1]] = true;
        }

        int[] dr = new int[]{0, 0, 1, -1};
        int[] dc = new int[]{-1, 1, 0, 0};

        while (!q.isEmpty()) {
            int n = q.size();
            boolean add = false;
            for (int i=0; i<n; i++) {
                int[] cell = q.remove();
                int r = cell[0];
                int c = cell[1];
                for (int j=0; j<4; j++) {
                    int nr = r + dr[j];
                    int nc = c + dc[j];

                    if (nr<0 || nc<0 || nr>=rows || nc>=cols)
                        continue;
                    if (grid[nr][nc] == 1 && !visit[nr][nc]) {
                        q.add(new int[]{nr, nc});
                        visit[nr][nc] = true;
                        add = true;
                    }
                }
            }   
            if (add) min++;
        }
        return min;
    }
}