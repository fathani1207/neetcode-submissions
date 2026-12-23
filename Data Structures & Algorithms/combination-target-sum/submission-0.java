class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        dfs(nums, target, 0, res, curr, 0);
        return res;
    }

    public void dfs(
        int[] nums, int target, int index, List<List<Integer>> res, List<Integer> curr, int total) {
        if (total == target) {
            res.add(new ArrayList<>(curr));
            return;
        }
        if (index >= nums.length || total > target) {
            return;
        }
        curr.add(nums[index]);
        dfs(nums, target, index, res, curr, total + nums[index]);
        curr.remove(curr.size() - 1);
        dfs(nums, target, index + 1, res, curr, total);
    }
}
