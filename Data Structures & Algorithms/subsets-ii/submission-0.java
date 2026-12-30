class Solution {
    int[] nums;
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<Integer> current = new ArrayList<>();
        Set<List<Integer>> result = new HashSet<>();
        Arrays.sort(nums);
        this.nums = nums;
        backtrack(0, current, result);
        return new ArrayList<>(result);
    }

    public void backtrack(int index, List<Integer> current, Set<List<Integer>> result) {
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
