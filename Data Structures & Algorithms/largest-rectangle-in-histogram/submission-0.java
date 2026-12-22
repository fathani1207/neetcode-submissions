class Solution {
    public int largestRectangleArea(int[] heights) {
        int max = 0;
        int n = heights.length;
        Stack<int[]> stack = new Stack<>();
        for (int i = 0; i < n; i++) {
            int start = i;
            while (!stack.isEmpty() && heights[i] <= stack.peek()[0]) {
                int[] rect = stack.pop();
                int w = i - rect[1];
                int a = rect[0] * w;
                max = Math.max(max, a);
                start = rect[1];
            }
            stack.push(new int[] {heights[i], start});
        }

        while (!stack.isEmpty()) {
            int[] rect = stack.pop();
            int w = n - rect[1];
            int a = w * rect[0];
            max = Math.max(max, a);
        }

        return max;
    }
}