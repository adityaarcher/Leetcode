class Solution {
    public int minCapability(int[] nums, int k) {
        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;
        for (int num : nums) {
            low = Math.min(low, num);
            high = Math.max(high, num);
        }
        while (low < high) {
            int mid = low + (high - low) / 2;

            if (canSteal(nums, k, mid)) {
                high = mid;     
            } else {
                low = mid + 1;  
            }
        }
        return low;
    }
    private boolean canSteal(int[] nums, int k, int cap) {
        int count = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] <= cap) {
                count++;
                i++; 
            }
            if (count >= k) {
                return true;
            }
        }
        return false;
    }
}