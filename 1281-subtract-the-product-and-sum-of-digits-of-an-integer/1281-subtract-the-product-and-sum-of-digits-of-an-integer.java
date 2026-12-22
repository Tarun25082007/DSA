class Solution {
    public int subtractProductAndSum(int n) {
        long p = 1 ;
        long s = 0 ;
        while (n>0){
            p *= n%10;
            s+=n%10;
            n/=10;
        }
        return (int)(p-s);
    }
}