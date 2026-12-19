class Solution {

    public int[] searchRange(int[] nums, int target) {

        int first = -1;
        int last = -1;

        int l = 0;
        int high = nums.length - 1;

     
        while (l <= high) {

            int g = (l + high) / 2;

            if (nums[g] < target) {
                l = g + 1;
            }
            else if (nums[g] > target) {
                high = g - 1;
            }
            else {
                first = g;
                high = g - 1;
            }
        }


        l = 0;
        high = nums.length - 1;

   
        while (l <= high) {

            int g = (l + high) / 2;

            if (nums[g] < target) {
                l = g + 1;
            }
            else if (nums[g] > target) {
                high = g - 1;
            }
            else {
                last = g;
                l = g + 1;
            }
        }

        return new int[]{first, last};
    }
}