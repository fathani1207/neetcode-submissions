class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        Set<List<Integer>> result = new HashSet<>();
        for (int i = 0; i < n; i++) {
            if(nums[i] > 0) break;
            int start = i + 1;
            int end = n - 1;
            while (start < end) {
                int m = nums[start] + nums[end] + nums[i];
                if (m == 0) {
                    List<Integer> triplet = new ArrayList<>();
                    triplet.add(nums[i]);
                    triplet.add(nums[start]);
                    triplet.add(nums[end]);
                    result.add(triplet);
                    ++start;
                    --end;
                } else if (m > 0) {
                    --end;
                } else {
                    ++start;
                }
            }
        }

        return new ArrayList<>(result);
    }
}