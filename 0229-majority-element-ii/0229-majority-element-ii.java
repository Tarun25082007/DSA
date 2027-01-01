class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int g1=nums[0];
        int g2=-1;
        int c1 = 1;
        int c2 = 0;
        int n = nums.length;
      
        for(int i = 1 ; i<n;i++){
         if(g1 == nums[i]){
            c1++;
         }
         else if (c2 == 0 ){
            g2 = nums[i];
            c2++;
         }
         else if (g2 == nums[i]){
            c2++; 
         }
         else if (c1 == 0 ){
            g1 = nums[i];
            c1++;
         }
         else{
            c1--;c2--;
         }
        }
        boolean x1 = false;
        boolean x2 = false ;
        int co1=0;
        int co2 = 0;
        for(int i = 0 ; i<n;i++){
        if(nums[i] == g1){
            co1++;
        }
        else if (nums[i] == g2){
            co2++;
        }
        }
        if(co1>n/3 && co2>n/3){
            return List.of(g1,g2);
        }
        else if (co1>n/3){
            return List.of(g1);
        }
        else if (co2>n/3){
            return List.of(g2);
        }
        return List.of();

    }
}