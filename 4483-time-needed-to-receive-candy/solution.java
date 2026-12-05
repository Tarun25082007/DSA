class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        int x = 0 ;
        int k = 12;
        while( numChildren+1>0){
            k=12;
            while(numAdults>0 && k>8){
                numAdults--;
                k--;
            }
           
             while(numChildren+1>0 && k>0){
                numChildren--;
                k--;
            }
            x+=5;
        }
        return x-5;
    }
}
