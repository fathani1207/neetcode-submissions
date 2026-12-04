class Solution {
    public int findMin(int[] nums) {
        int n = nums.length;
        int l = 0;
        int r = n / 2;
        int min1 = nums[l];

        while (l <= r ) {
            int mid = (r + l) / 2;
            if (nums[mid] < min1) {
                min1 = nums[mid];
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }

        l = n / 2;
        r = n - 1;
        int min2 = nums[l];
        while (l <= r) {
            int mid = (r + l) / 2;
            if (nums[mid] < min2) {
                min2 = nums[mid];
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }
        return Math.min(min1, min2);
    }
}
