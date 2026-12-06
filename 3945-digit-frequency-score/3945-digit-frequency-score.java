class Solution {
    public int digitFrequencyScore(int n) {
       int[] x = new int[10];
        int temp ;
        while(n>0){
            temp = n%10;
            x[temp]++;
            n= n/10;
        }
        int r =0 ;
        for(int i = 0 ;i<x.length ;i++){
              r += i * x[i];
        }
        return r ;
    }
}