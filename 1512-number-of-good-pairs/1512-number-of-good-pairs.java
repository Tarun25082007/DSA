class Solution {
    public int numIdenticalPairs(int[] nums) {
       HashMap<Integer,Integer> x = new HashMap<>();
       int c = 0 ;
       for(int i = 0 ; i<nums.length ;i++){
        c+=x.getOrDefault(nums[i],0);
        x.put(nums[i],x.getOrDefault(nums[i],0)+1);
       } 
       return c ;
    }
}