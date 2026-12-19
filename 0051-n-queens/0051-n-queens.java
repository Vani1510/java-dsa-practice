import java.util.*;

class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> res = new ArrayList<>();
        char[][] board = new char[n][n];
        for (char[] row : board) Arrays.fill(row, '.');
        dfs(0, board, res);
        return res;
    }

    void dfs(int row, char[][] board, List<List<String>> res) {
        int n = board.length;
        if (row == n) {
            List<String> ans = new ArrayList<>();
            for (char[] r : board) ans.add(new String(r));
            res.add(ans);
            return;
        }

        for (int col = 0; col < n; col++) {
            if (isSafe(board, row, col)) {
                board[row][col] = 'Q';
                dfs(row + 1, board, res);
                board[row][col] = '.';
            }
        }
    }

    boolean isSafe(char[][] board, int row, int col) {
        int n = board.length;

        // Straight up (same column)
        for (int r = row - 1; r >= 0; r--) {
            if (board[r][col] == 'Q') return false;
        }

        // Up-left diagonal
        for (int r = row - 1, c = col - 1; r >= 0 && c >= 0; r--, c--) {
            if (board[r][c] == 'Q') return false;
        }

        // Up-right diagonal
        for (int r = row - 1, c = col + 1; r >= 0 && c < n; r--, c++) {
            if (board[r][c] == 'Q') return false;
        }

        return true;
    }
}