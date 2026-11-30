class Solution {
    public int[] singleNumber(int[] nums) {
        if (nums.length == 2){
            return nums;
        }
      long  x = 0 ;
        for (int i = 0 ;i<nums.length ;i++){
            x ^= nums[i];
        }
       long  temp =1 ;
       while ((x & temp) == 0) {
    temp <<= 1;
}
        long y = 0 ;
        long z = 0 ;
        for (int i = 0 ; i<nums.length;i++){
        if ((nums[i]&temp) !=0 ){
         y ^= nums[i];
        }
        else{
         z ^= nums[i];
        }
        }
        int[] a = {(int)y,(int)z};
        return a ; 
    }
}
