class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int l = 1;
        int r = 0;
        for (int x : piles) {
            r = Math.max(x, r);
        }
        int ans = r;
        while (l <= r) {
            int mid = (r + l) / 2;
            long hours = 0;
            for (int j : piles) {
                hours += (j + (long) mid - 1) / mid;
            }
            if (hours <= h) {
                ans = mid;
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }

        return ans;
    }
}
