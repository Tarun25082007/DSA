class Solution {
    public int singleNumber(int[] nums) {
       int x = 0 ;
     long mask = 1 ;
     int sum = 0;
     while (mask <= (long)Integer.MAX_VALUE+1){
     for(int i = 0 ;i<nums.length ;i++){
          if((mask & nums[i])!=0){
            sum++;
          }
     }
     if (sum % 3 == 1){
         x = x | (int)mask ;
     }
     sum = 0 ;
    mask = mask<<1;
     }
     return x ; 
    }
}
