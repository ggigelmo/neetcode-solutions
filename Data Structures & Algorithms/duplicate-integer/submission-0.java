class Solution {
    public boolean hasDuplicate(int[] nums) {
        // Obvious solution is to use 2 nested forloops
        //But the goal is O(n) time
        for(int i = 0; i <= nums.length; i++)
        {
            if (i + 1 < nums.length){
                if (nums[i] == nums[i + 1])
                {
                    return true;
                }
            }
        }
        return false;
    }
}