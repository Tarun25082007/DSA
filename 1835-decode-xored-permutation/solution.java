class Solution {
    public int[] decode(int[] encoded) {
        int x = 0 ;
        for (int i = 1 ;i<=encoded.length+1;i++){
            x ^= i;
        }
        // i have x which is xor of all elements 
        for (int i = 1 ;i<encoded.length ; i=i+2){
            x ^= encoded[i];
            //here x will become the 1st element 
        }
        int[] y = new int[encoded.length +1];
        y[0] = x ;
        for (int i = 1 ; i<y.length;i++){
             y[i] = y[i-1]^encoded[i-1];
        }
        return y;
    }
}
