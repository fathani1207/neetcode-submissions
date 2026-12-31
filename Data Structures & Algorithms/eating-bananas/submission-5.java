class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int l = 1;
        int r = 0;
        for (int p : piles) {
            r = Math.max(r, p);
        }
        int ans = r;
        while (l < r) {
            int m = (l + r) / 2;
            int hour = 0;
            for (int p : piles) {
                hour += (p + (long) m - 1) / m;
            }
            if(hour <= h){
                ans = Math.min(m, ans);
                r = m;
            } else {
                l = m + 1;
            }
        }

        return ans;
    }
}
