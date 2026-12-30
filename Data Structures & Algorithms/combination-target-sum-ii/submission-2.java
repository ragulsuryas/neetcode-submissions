class Solution {
    int[] nums;
    int target;
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        HashSet<List<Integer>> result = new HashSet<>();
        List<Integer> current = new ArrayList<>();
        Arrays.sort(candidates);
        this.nums = candidates;
        this.target = target;
        backtrack(0, current, result, target);
        return new ArrayList<>(result);
    }

    public void backtrack(int index, List<Integer> current, HashSet<List<Integer>> result, int t) {
        if (t == 0) {
            result.add(new ArrayList<>(current));
            return;
        }
        if (index == nums.length || t < 0) return;
        current.add(nums[index]);
        backtrack(index+1, current, result, t-nums[index]);
        current.remove(current.size()-1);
        int next = index + 1;
        while (next < nums.length && nums[index] == nums[next]) {
            next++;
        }
        backtrack(next, current, result, t);
    }
}
