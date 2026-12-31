class Solution {
    Set<String> set;

    public boolean exist(char[][] board, String word) {
        if (word == null || word.isEmpty()) {
            return false;
        }
        int n = board.length;
        int m = board[0].length;
        set = new HashSet<>();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (dfs(board, word, 0, i, j)) {
                    return true;
                }
            }
        }

        return false;
    }

    public boolean dfs(char[][] board, String word, int index, int i, int j) {
        if (index == word.length()) {
            return true;
        }
        if (i < 0 || i >= board.length || j < 0 || j >= board[0].length
                || board[i][j] != word.charAt(index) || this.set.contains(i + "," + j)) {
            return false;
        }
        this.set.add(i + "," + j);
        boolean res = dfs(board, word, index + 1, i + 1, j)
                || dfs(board, word, index + 1, i - 1, j)
                || dfs(board, word, index + 1, i, j + 1)
                || dfs(board, word, index + 1, i, j - 1);

        this.set.remove(i + "," + j);
        return res;
    }
}
