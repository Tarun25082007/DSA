class Solution {
    public int minElement(int[] nums) {
       int min = 9*10 ;
    int temp;
       for(int i = 0 ;i<nums.length ;i++){
        temp =0 ;
        while(nums[i] >0){
         temp+= nums[i]%10 ;
         nums[i] /=10;
        }
        min = (min<temp)?min : temp ;
       }
       return min ;

    }
}