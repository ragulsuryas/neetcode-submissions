class Solution {
    public boolean isValidSudoku(char[][] board) {
        int visited[] = new int[10];
        for (int i=0; i<9; i+=3) {
            for (int j=0; j<9; j+=3) {
                for (int k=0; k<3; k++) {
                    for (int l=0; l<3; l++) {
                        if (board[i+k][j+l] == '.') continue;
                        visited[board[i+k][j+l]-'0']++;
                    }
                }
                for (int m=1; m<10; m++) {
                    if (visited[m] > 1) return false;
                }
                Arrays.fill(visited, 0);
            }
        }
        for (int i=0; i<9; i++) {
            for (int j=0; j<9; j++) {
                if (board[i][j] == '.') continue;
                visited[board[i][j]-'0']++;
            }
            for (int m=1; m<10; m++) {
                if (visited[m] > 1) return false;
            }
            Arrays.fill(visited, 0);
            for (int j=0; j<9; j++) {
                if (board[j][i] == '.') continue;
                visited[board[j][i]-'0']++;
            }
            for (int m=1; m<10; m++) {
                if (visited[m] > 1) return false;
            }
            Arrays.fill(visited, 0);
        }
        return true;
    }
}
