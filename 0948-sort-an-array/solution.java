class Solution {
    public int[] sortArray(int[] nums) {
        //can be done using merge or quick which i dont remember doing it using count as space auxilary is o(1)
        int[] x = new int[100001];
        for (int i = 0 ;i<nums.length ;i++){
            x[nums[i]+50000]++;
        }
        int j = 0 ;
        for(int i = 0 ;i<x.length ;i++){
            while (x[i] != 0 ){
                nums[j++] = i - 50000;
                x[i]--;
            }
        }
        return nums;
    }
}
