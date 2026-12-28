class Solution {
    public int search(int[] nums, int target) {
       return search(nums, target, 0, nums.length-1); 
    }

    static int search(int[] nums, int target, int low, int high) {
        if (low > high) return -1;
        int mid = (high+low)/2;
        if (nums[mid] == target) return mid;
        else if (nums[mid] < target) {
            return search(nums, target, mid+1, high);
        } else {
            return search(nums, target, low, mid-1);
        }
    }
}
