class Solution {
    public int minDeletion(String s, int k) {
        int[] x = new int [26];
        int total = 0 ;
        for(int i = 0 ; i<s.length();i++){
            x[s.charAt(i) - 'a']++;
            if( x[s.charAt(i) - 'a'] == 1){
                total++;
            }
        }
        if(k >= total ){
            return 0 ;
        }
        Arrays.sort(x);
        int min = 0 ;
        for(int i = 0 ;i<x.length ;i++){
            if(x[i] > 0 ){
               min+=x[i];
               total -- ;
            }
            if(total == k ){
                return min ;
            }
        }
        return min ;
    
    }
}