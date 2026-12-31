class Solution {
    int majorityelemet(List<Integer> nums){
   int el =0;
        int c = 0 ;
        for(int i = 0 ;i<nums.size() ;i++){
              if(c == 0){
                el = nums.get(i);
                c = 1;
              }
              else {
                if(el == nums.get(i)){
                    c++;
                }
                else{
                    c--;
                }
              }
        }
return el;
    }

    public int minimumIndex(List<Integer> nums) {
        int x = majorityelemet(nums);
        int c = 0 ;
        for(int i = 0 ;i<nums.size() ;i++){
if(x == nums.get(i)){
    c++;
} }
  int l = 0 ;
  int r = c;
  for(int i = 0 ;i<nums.size();i++){
   if(nums.get(i)==x){
    l++;r--;
   }
     if((l>(i+1)/2)&&(r > (nums.size()-1-i)/2)){
        return i ;
     }

  }
  return -1 ;


    }
}