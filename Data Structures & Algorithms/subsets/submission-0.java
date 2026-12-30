class Solution {
    int[] nums;
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        this.nums = nums;
        backtrack(0, current, result);
        return result;
    }

    public void backtrack(int index, List<Integer> current, List<List<Integer>> result) {
        if (index == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }
        current.add(nums[index]);
        backtrack(index+1, current, result);
        current.remove(current.size()-1);
        backtrack(index+1, current, result);
    }
}
