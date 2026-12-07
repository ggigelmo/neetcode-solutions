class Solution {
    public int search(int[] nums, int target) {
        int low = 0;
        int high = nums.length -1;
        int mid;
        int middle;
        while (low < high){
            mid = (high - low  + 1)/2; // +1 because we are with ints, and dividing doesn't round
            middle = nums[mid];
            if (middle < target){
                high = mid - 1;
            }
            else if (middle > target){
                low = mid + 1;
            }
            else{
                return mid;
            }
        }
        return -1;

        
    }
}
