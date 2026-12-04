class Solution {
    public String frequencySort(String s) {
        int[] count = new int[128];
        //int ,char all fit in 128 
        StringBuilder q =new StringBuilder();
         ArrayList<ArrayList<Character>> x = new ArrayList<>();
        for(int i = 0 ;i<s.length() ; i++){
            count[(int)s.charAt(i)]++;
        }
         for(int i = 0 ;i<count.length + s.length() ;i++){
        x.add(new ArrayList<>());
    }
    for(int i = 0 ;i<count.length ;i++){
        x.get(count[i]).add((char)i);
    }
    for(int i = x.size()-1;i>=0;i--){
        int k = 0 ;
        while(x.get(i).size()>k){
            for(int j = 0 ;j<i;j++){
                q.append(x.get(i).get(k));
            }
            k++;
        }

    }
    return String.valueOf(q);
    
    
    }
}
