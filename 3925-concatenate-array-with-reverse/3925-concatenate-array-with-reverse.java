class Solution {
    public int[] concatWithReverse(int[] nums) {
         int[] x = new int[nums.length*2];
        for(int i =0 ;i<nums.length;i++){
            x[i] = nums[i];
        }
        int j = nums.length;
        for(int i = nums.length-1;i>=0;i--,j++){
            x[j] = nums[i];
        }
        return x;
    }
}