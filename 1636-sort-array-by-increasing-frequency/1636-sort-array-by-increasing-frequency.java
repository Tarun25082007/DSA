class Solution {
    public int[] frequencySort(int[] nums) {
        int[] x = new int [201];
        for(int i = 0 ;i<nums.length ;i++){
            x[nums[i]+100]++;
        }
        ArrayList<PriorityQueue<Integer>> y = new ArrayList<>();
        for(int i = 0 ; i<=nums.length ;i++){
       y.add(new PriorityQueue<>(Comparator.reverseOrder()));
        }
        for(int i = 0 ;i<x.length ;i++){
            if(x[i]>0){
             y.get(x[i]).add(i-100);
            }
        }
        int j = 0 ;
        int temp = 0 ;
        for(int i = 0;i<y.size();i++){
            while(!y.get(i).isEmpty()){
                   temp = y.get(i).remove();
                   for(int k = 0 ;k<i;k++)
               { nums[j++] = temp ;}
            }
        }
        return nums;
    }
}