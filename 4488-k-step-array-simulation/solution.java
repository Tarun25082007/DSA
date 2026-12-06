class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int[] x = new int[nums.length];
        for(int i = 0 ;i<x.length ;i++){
            x[i] = nums[i];
        }
         int j  ;
        int n = nums.length ;
        for(int i = 0 ;i<k;i++){
           j=0 ;
            while(j<x.length){
                if(j == 0 && j!=n-1 ){
                    if(nums[j] <= nums[j+1])
                    {
                        x[j]--;
                    }
                }
                else if(j == n-1 && j!=0 ){
                    if(nums[j] > nums[j-1])
                    {
                        x[j]++;
                    }
                }
                else{
                    if(nums[j] > nums[j-1])
                    {
                        x[j]++;
                    }
                      if(nums[j] <= nums[j+1])
                    {
                        x[j]--;
                    }
                    
                }
                j++;
               
            }
             for(int l = 0 ;l<nums.length ;l++){
                    nums[l] = x[l];
                }
            
        }
        return x;
    }
}
