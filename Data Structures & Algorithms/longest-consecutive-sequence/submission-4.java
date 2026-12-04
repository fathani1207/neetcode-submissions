class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;
        if (n < 1) {
            return 0;
        }
        Set<Integer> set = new TreeSet<>();
        for (int i = 0; i < n; i++) {
            set.add(nums[i]);
        }
        List<Integer> list = new ArrayList<>(set);
        int max = 1;
        n = set.size();
        int count = 1;
        for (int i = 0; i < n - 1; i++) {
            if (list.get(i) + 1 == list.get(i + 1)) {
                count += 1;
                max = Math.max(count, max);
            } else {
                max = Math.max(count, max);
                count = 1;
            }
        }

        return max;
    }
}
