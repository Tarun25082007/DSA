class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int[] x = new int[101];
        for (int i = 0 ;i<nums.length ;i++){
            x[nums[i]]++;
        }
        for (int i = 1 ;i<x.length ;i++){
                x[i] += x[i-1];
        }
        for(int i = 0 ; i<nums.length ;i++){
          if(nums[i]== 0){
            continue;
          }
          nums[i] = x[nums[i]-1];
        }
        return nums;
    }
}
