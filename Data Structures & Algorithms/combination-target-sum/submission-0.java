class Solution {
    int[] nums;
    int target;
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        this.nums = nums;
        this.target = target;
        backtrack(0, result, current);
        return result;
    }

    public void backtrack(int index, List<List<Integer>> result, List<Integer> current) {
        int sum = 0;
        for (int element: current) {
            sum += element;
        }
        if (sum == target) {
            result.add(new ArrayList<>(current));
            return;
        }
        if (sum > target || index == nums.length) {
            return;
        }
        current.add(nums[index]);
        backtrack(index, result, current);
        current.remove(current.size()-1);
        backtrack(index+1, result, current);
    }
}
