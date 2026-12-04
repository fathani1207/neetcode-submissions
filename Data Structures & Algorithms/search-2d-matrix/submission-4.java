class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int n = matrix.length;
        int m = matrix[0].length;
        int up = 0;
        int down = n - 1;
        while (up <= down) {
            int mid = (down + up) / 2;
            if (matrix[mid][m - 1] < target) {
                up = mid + 1;
            } else if (matrix[mid][0] > target) {
                down = mid - 1;
            } else {
                break;
            }
        }

        if (up > down) {
            return false;
        }

        int left = 0;
        int right = m - 1;
        int row = (up + down) / 2;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (matrix[row][mid] == target) {
                return true;
            } else if (matrix[row][mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return false;
    }
}
