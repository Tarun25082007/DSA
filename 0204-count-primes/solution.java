class Solution {
    public int countPrimes(int n) {
        // normal method is very long time 
        // i use siere of eratos
        // mymethod  
        // boolean[] ary = new boolean[n];
        // Arrays.fill(ary,true);
        // for (int i = 2 ; i*i < n ; i++){
        //     if (ary[i] == false ){
        //         continue;
        //     }
        //     int j = i*i ;
        //     while ( j< n){
                
        //         ary[j] = false ;
        //         j+=i;

        //     }
        // }
        // int count = 0 ;
        // for (int i = 2 ; i < n ; i++){
        //        if (ary[i] == true ){
        //         count++;
        //        }
        // }
        // return count ;
        if (n<=1){
            return 0 ;
        }
           boolean[] ary = new boolean[n];
           int count =0 ;
           for (int i = 2 ; i <n ; i ++){
            if (!ary[i]){
                count ++;
                for (long j = (long)i*i; j<n; j+=i){
                    ary[(int)j] = true;
                }
            }
           }
           return count ;
    }
}
