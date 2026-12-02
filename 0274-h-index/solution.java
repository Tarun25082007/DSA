class Solution {
    public int hIndex(int[] citations) {
        int[] x = new int[1001];
        for(int i = 0 ;i<citations.length ;i++){
            x[citations[i]]++;
        }
        //post fix sum
        for (int i = 999 ;i>=0;i--){
              x[i]+= x[i+1];
        } 
        for(int i = 1000 ;i>=0;i--){
            if(i<=x[i]){
                return i ;
            }
        }
        return 0;
    }
}
