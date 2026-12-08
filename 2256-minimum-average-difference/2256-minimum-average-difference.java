class Solution {
    public int minimumAverageDifference(int[] nums) {
       //value to store the min index 
        int min = -1;
        //prefix sum 
        long[] y = new long[nums.length];
        y[0] = nums[0];
        for(int i = 1 ; i<nums.length ;i++){
               y[i] = y[i-1] + nums[i];
        }
        long[] x = new long[nums.length];
        for(int i = 0 ; i <nums.length ; i++){
            if( i == nums.length -1 ){
                x[i] = Math.abs(y[i]/(i+1));
            }
            else{
        x[i] = Math.abs((y[i]/(i+1)) - ((y[nums.length-1] - y[i])/(nums.length-i-1)));}
        if(min == -1){
            min = 0 ;
        }
        else{
            if(x[i] < x[min]){
                min = i ;
            }
        }
        }

        return min ;
    }
}