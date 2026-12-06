class Solution {
    public int minOperations(int[] nums) {
        HashMap<Integer,Integer> m = new HashMap<>();
        int count = 0;
        int f =0;
        int l = nums.length-1;
        int temp = 0 ;
        int temp2 = 0 ;
        for(int i = 0 ;i<nums.length/2;i++){
            
            temp = nums[f];
            temp2 = nums[l];
            while(m.containsKey(temp)){
               int parent = m.get(temp);
                if(m.containsKey(parent)){
                    int gp = m.get(parent);
                    m.put(temp,gp);
                    temp = gp;
                }
                else{
                    temp = parent;
                }
                
            }
              while(m.containsKey(temp2)){
               int parent = m.get(temp2);
                if(m.containsKey(parent)){
                    int gp = m.get(parent);
                    m.put(temp2,gp);
                temp2 = gp;
                }
                else{
                    temp2 = parent;
                }
                
            }
            if(temp!=temp2){
             count++;
                m.put(temp,temp2);
            } 
            f++;
            l--;
        }
        return count;
    }
}
