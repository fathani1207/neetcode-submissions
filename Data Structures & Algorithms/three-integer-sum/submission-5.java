class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (nums[i] > 0)
                break;
            // skip duplicate anchors
            if (i > 0 && nums[i] == nums[i - 1])
                continue;
            int start = i + 1;
            int end = n - 1;
            while (start < end) {
                int m = nums[start] + nums[end] + nums[i];
                if (m > 0) {
                    --end;
                } else if (m < 0) {
                    ++start;
                } else if (m == 0) {
                    result.add(Arrays.asList(nums[i], nums[start], nums[end]));
                    ++start;
                    --end;

                    // skip duplicate left values
                    while (start < end && nums[start] == nums[start - 1]) {
                        start++;
                    }

                    // skip duplicate right values
                    while (start < end && nums[end] == nums[end + 1]) {
                        end--;
                    }
                }
            }
        }

        return result;
    }
}