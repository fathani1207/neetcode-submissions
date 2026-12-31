class Solution {
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[][] visited = grid;
        Queue<int[]> queue = new LinkedList<>();
        int countFreshOrange = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (visited[i][j] == 2) {
                    queue.offer(new int[] {i, j});
                } else if (visited[i][j] == 1) {
                    countFreshOrange++;
                }
            }
        }
        if (countFreshOrange == 0) {
            return 0;
        }
        if (queue.isEmpty()) {
            return -1;
        }
        int count = -1;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, -1}, {0, 1}};
        while (!queue.isEmpty()) {
            int size = queue.size();
            while (size-- > 0) {
                int[] cell = queue.poll();
                int x = cell[0];
                int y = cell[1];
                for (int[] dir : dirs) {
                    int i = x + dir[0];
                    int j = y + dir[1];
                    if (i >= 0 && i < n && j >= 0 && j < m && visited[i][j] == 1) {
                        visited[i][j] = 2;
                        countFreshOrange--;
                        queue.offer(new int[] {i, j});
                    }
                }
            }
            count++;
        }

        if (countFreshOrange == 0)
            return count;
        return -1;
    }
}