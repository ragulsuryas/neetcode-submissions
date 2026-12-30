class Solution {
    int[] nums;
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        this.nums = nums;
        backtrack(result, current);
        return result;
    }

    public void backtrack(List<List<Integer>> result, List<Integer> current) {
        if (nums.length == current.size()) {
            result.add(new ArrayList<>(current));
            return;
        }
        for (int i=0; i<nums.length; i++) {
            if (current.contains(nums[i])) continue;
            current.add(nums[i]);
            backtrack(result, current);
            current.remove(current.size() - 1);
        }
    }
}
