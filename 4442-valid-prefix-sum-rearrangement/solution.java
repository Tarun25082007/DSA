class Solution {
    public int[] rearrangeArray(int[] nums, long k) {
        long[] x = new long[nums.length];
        if (nums[0] == k) {
            for (int i = 1; i < nums.length; i++) {
                if (nums[i] != k) {
                    nums[0] = nums[i];
                    nums[i] = (int) k;
                    break;
                }
            }
        }
        if(nums.length>1){
            if(nums[nums.length - 1] == nums[nums.length -2 ]){
               for(int i = 0 ;i<nums.length -2;i++){
                if(nums[i] != nums[nums.length -2]){
                    if(i == 0 && nums[nums.length -2 ] ==k){
                        continue;
                    }
                    nums[i]+=nums[nums.length-2];
                    nums[nums.length-2] = nums[i] - nums[nums.length-2];
                    nums[i] = nums[i] - nums[nums.length-2];
                    break ;
                }
               } 
            }
        }
        int temp = nums[0];
        if (temp > k) {
            return nums;
        }
        x[0] = nums[0];
        for (int i = 1; i < x.length; i++) {
            x[i] = x[i - 1] + nums[i];
            temp = nums[i];
            if (temp > k) {
                nums[i] = nums[0];
                nums[0] = temp;
                return nums;
            }
        }
        if (x[x.length - 1] == k) {
            return new int[0];
        }
        int i = 0;
        while (i < nums.length - 1) {
            if (x[i] + nums[i + 1] == k) {
                for (int j = i + 1; j < nums.length; j++) {
                    if (nums[j] != nums[i + 1]) {
                        temp = nums[j];
                        nums[j] = nums[i + 1];
                        nums[i + 1] = temp;
                        break;
                    }
                }
            }
           
            i++;
        }
        if(x[0] == k){
            return new int[0];
        }
        for(int f = 1 ;f<nums.length ;f++){
            x[f] = x[f-1] + nums[f];
             if(x[f] == k){
            return new int[0];
        }
        }
 
        return nums;
    }
}
