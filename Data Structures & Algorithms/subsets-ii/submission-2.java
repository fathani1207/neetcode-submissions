class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        dfs(nums, 0, res, new ArrayList<>());
        return new ArrayList<>(res);
    }

    public void dfs(int[] nums, int index, List<List<Integer>> res, List<Integer> sub) {
        if (index == nums.length) {
            res.add(new ArrayList<>(sub));
            return;
        }
        sub.add(nums[index]);
        dfs(nums, index + 1, res, sub);
        sub.remove(sub.size() - 1);
        while (index < nums.length - 1 && nums[index] == nums[index + 1]) {
            index++;
        }
        dfs(nums, index + 1, res, sub);
    }
}
