class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> x = new HashMap<>();
        for(int i  = 0 ;i<nums.length ;i++){
            x.put(nums[i],i);
        }
        int temp  = 0;
        for(int i = 0 ;i<operations.length ;i++){
            temp = x.get(operations[i][0]);
            nums[temp] = operations[i][1];
            x.remove(operations[i][0]);
            x.put(nums[temp],temp);
        }
        return nums;
    }
}