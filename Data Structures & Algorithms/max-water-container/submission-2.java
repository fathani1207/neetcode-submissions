class Solution {
    public int maxArea(int[] heights) {
        int n = heights.length;
        int l = 0;
        int r = n - 1;
        int max = 0;
        while (l <= r) {
            int water = Math.min(heights[r], heights[l]) * (r - l);
            if (water >= max) {
                max = water;
            }
            if (heights[r] > heights[l]) {
                l++;
            } else {
                r--;
            }
        }

        return max;
    }
}
