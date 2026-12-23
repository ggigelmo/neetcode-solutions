class Solution {
    public int[] twoSum(int[] nums, int target) {
        //add everything on a hash set
        int[] solution = new int[2];
        int difference;
        HashSet<Integer> table = new HashSet<>();
        for (int i = 0; i < nums.length; i++){
            
            difference = target - nums[i];
            if (table.contains(difference) == true){
                solution[1] = i;
                solution[0] = 0;
                for (int j = 0; j <= i + 1 ; j++){
                    if (nums[j] == difference && j != i){
                        solution[0] = j;
                    }
                    break;
                }
                return solution;
            }
            else{
                table.add(nums[i]);
            }
        }
        return solution;



    }
}
