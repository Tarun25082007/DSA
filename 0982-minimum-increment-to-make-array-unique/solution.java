class Solution {
    public int minIncrementForUnique(int[] nums) {
        int[] x = new int [200001];
        int ans = 0 ;
    for(int i = 0 ;i <nums.length ;i++){
       x[nums[i]]++;
    }
    for(int i = 0 ; i<x.length ;i++){
       if(x[i] >1){
        ans+= x[i] -1;
        x[i+1]+=x[i] -1;
       }
    }
   


        return ans ;

    }
}
