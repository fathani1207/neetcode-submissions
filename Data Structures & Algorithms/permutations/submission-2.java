class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> perm = new ArrayList<>();
        dfs(nums, res, new ArrayList<>());

        return res;
    }

    public void dfs(int[] nums, List<List<Integer>> res, List<Integer> curr) {
        if (curr.size() == nums.length) {
            res.add(new ArrayList<>(curr));
            return;
        }
        for (int x : nums) {
            if (!curr.contains(x)) {
                curr.add(x);
                dfs(nums, res, curr);
                curr.remove(curr.size() - 1);
            }
        }
    }
}