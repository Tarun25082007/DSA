class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int a = k ;
      ArrayList<ArrayList<Integer>> x  = new ArrayList<>();
      int[] y = new int[20001];
      for(int i = 0 ;i<nums.length ;i++){
        y[nums[i]+10000]++;
      }
      //use max frequency 
      for(int i = 0 ;i<=100000;i++){
        x.add(new ArrayList<>());
      }
      for(int i = 0 ;i<y.length;i++){
        x.get(y[i]).add(i);
      }
      ArrayList<Integer> m = new ArrayList<>();
     int  i = 100000;
      while (k>0 && i>=0){
       if(x.get(i).size()>0){
        m.addAll(x.get(i));
        k-=x.get(i).size();
       }
       i--;
      }
     int[] l = new int[a];
     for(int g = 0 ; g <a ; g++){
        l[g] = m.get(g)-10000;
     }
      return l;
        
    }
}
