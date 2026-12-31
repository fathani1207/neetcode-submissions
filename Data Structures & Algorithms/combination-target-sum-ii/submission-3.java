class Solution {
    public List<List<Integer>> combinationSum2(int[] nums, int target) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        dfs(nums, 0, res, new ArrayList<>(), target);
        return res;
    }

    public void dfs(int[] nums, int i, List<List<Integer>> res, List<Integer> sub, int t) {
        if (t == 0) {
            res.add(new ArrayList<>(sub));
            return;
        }
        if (t < 0) {
            return;
        }
        for (int j = i; j < nums.length; j++) {
            if (j > i && nums[j] == nums[j - 1]) {
                continue;
            }
            if (nums[j] > t) {
                break;
            }
            sub.add(nums[j]);
            dfs(nums, j + 1, res, sub, t - nums[j]);
            sub.remove(sub.size() - 1);
        }
    }
}
