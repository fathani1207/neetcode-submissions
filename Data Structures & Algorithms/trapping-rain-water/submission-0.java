class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int l = 0;
        int r = 0;
        int[] max_left = new int[n];
        int[] max_right = new int[n];
        for(int i = 0, j = n - 1; i < n && j >= 0; i++, j--){
            max_left[i] = l;
            max_right[j] = r;
            l = Math.max(l, height[i]);
            r = Math.max(r, height[j]);
        }
        int sum = 0;
        for(int i = 0; i < n; i++){
            int pot = Math.min(max_left[i], max_right[i]);
            sum += Math.max(0, pot - height[i]);
        }


        return sum;
    }
}
