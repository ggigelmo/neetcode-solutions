class Solution {
    public int[] twoSum(int[] nums, int target) {
        int difference;
        int[] solution = new int[2];
        //HashMap(value,index)
        HashMap<Integer, Integer> visited = new HashMap<>();
        for (int i = 0; i < nums.length; i++){
            difference = target - nums[i];
            if (visited.containsKey(difference) == false){
                visited.put(nums[i], i);
            }
            else{
                solution[1] = i;
                solution[0] = visited.get(difference);
                break;
            }
            
        }
        return solution;
    }
}
