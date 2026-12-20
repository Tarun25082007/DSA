class Solution {
    public int countPairs(List<Integer> nums, int target) {
        // sort with 2 pointer can be done but constrain less so o(n2)
        int count = 0 ;
        for(int i = 0 ; i<nums.size() ;i++){
            for(int j = i+1;j<nums.size() ;j++){
                if(nums.get(i) + nums.get(j) < target){
                    count++;
                }
            }
        }
        return count ;
    }
}