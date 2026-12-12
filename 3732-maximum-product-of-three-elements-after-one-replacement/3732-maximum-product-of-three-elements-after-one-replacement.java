class Solution {
    public long maxProduct(int[] nums) {
        int max1 = -1,max2 =-1 ,max3 = -1 ;
        for(int i = 0 ; i<nums.length ;i++){
               if(max1 == -1 || Math.abs(nums[max1]) < Math.abs(nums[i])){
                
                 max3 = max2;  max2 = max1;
                max1 = i ;
               
              
               }
               else if(max2 == -1 || Math.abs(nums[max2]) <= Math.abs(nums[i])){
                 max3 = max2;  max2 = i ;
             
               }
               else if(max3 == -1 || Math.abs(nums[max3]) <= Math.abs(nums[i])){
                max3 = i ;
               }      
        }
      
       if((nums[max1]>0 && nums[max2] > 0) || (nums[max1]<0 && nums[max2] < 0)){
        nums[max3] = 100000;
       }
       else {
        nums[max3] = -100000;
       }
       return (long)nums[max1]*nums[max2]*nums[max3];
    }
}