class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> sub = new ArrayList<>();
        subset(nums, 0, result, sub);
        return result;
    }

    public void subset(int[] nums, int index, List<List<Integer>> result, List<Integer> sub){
        if(index == nums.length){
            result.add(new ArrayList<>(sub));
            return;
        }
        sub.add(nums[index]);
        subset(nums, index + 1, result, sub);

        sub.remove(sub.size() - 1);
        subset(nums, index + 1, result, sub);
    }
}
