class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> sub = new ArrayList<>();
        dfs(nums, 0, res, sub, target, 0);
        return res;
    }

    public void dfs(int[]nums, int index, List<List<Integer>> res, List<Integer> sub, int target, int curr){
        if(curr == target){
            res.add(new ArrayList<>(sub));
            return;
        }
        if(index >= nums.length || curr > target){
            return;
        }
        sub.add(nums[index]);
        dfs(nums, index, res, sub, target, curr + nums[index]);
        sub.remove(sub.size() - 1);
        dfs(nums, index + 1, res, sub, target, curr);
    }
    
}
