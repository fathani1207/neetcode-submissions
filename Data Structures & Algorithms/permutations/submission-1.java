class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        dfs(nums, 0, res, new ArrayList<>());
        return res;
    }

    public void dfs(int[] nums, int index, List<List<Integer>> res, List<Integer> curr) {
        if(index == nums.length){
            res.add(new ArrayList<>(curr));
        }
        for(int x : nums){
            if(!curr.contains(x)){
                curr.add(x);
                dfs(nums, index + 1, res, curr);
                curr.remove(curr.size() - 1);
            }
        }
    }
}
