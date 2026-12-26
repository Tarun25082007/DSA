class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] x = new int[101];
        for(int i = 0 ;i<bulbs.size();i++){
            x[bulbs.get(i)]++;
        }
        List<Integer> m = new ArrayList<>();
        for(int i = 0;  i <x.length ;i++){
              if(x[i]%2 !=0){
                m.add(i);
              }
        }
        return m ; 
    }
}