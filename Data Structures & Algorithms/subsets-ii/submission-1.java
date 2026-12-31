class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        Set<List<Integer>> res = new HashSet<>();
        dfs(nums, 0, res, new ArrayList<>());
        return new ArrayList<>(res);
    }

    public void dfs(int[] nums, int index, Set<List<Integer>> res, List<Integer> sub) {
        if (index == nums.length) {
            res.add(new ArrayList<>(sub));
            return;
        }
        sub.add(nums[index]);
        dfs(nums, index + 1, res, sub);
        sub.remove(sub.size() - 1);
        dfs(nums, index + 1, res, sub);
    }
}
