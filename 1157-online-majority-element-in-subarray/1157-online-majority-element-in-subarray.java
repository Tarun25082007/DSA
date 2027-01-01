class MajorityChecker {
public int[] x;
    public MajorityChecker(int[] arr) {
        x = arr;
    }
    
    public int query(int left, int right, int threshold) {
        int g1 = 0;int c1 = 0;
        for(int i = left ;i<=right ;i++){
                if(c1 == 0){
                    g1 = x[i];
                    c1++;
                }
                else if (g1 == x[i]){
                    c1++;
                }
                else{c1--;}
        }
        int c = 0 ;
        for(int i = left ;i<=right;i++){
               if (g1 == x[i]){
                    c++;
                }
        }
        if(c>=threshold){
            return g1;

        }
        else 
    {
        return -1;
    }
    }
}

/**
 * Your MajorityChecker object will be instantiated and called as such:
 * MajorityChecker obj = new MajorityChecker(arr);
 * int param_1 = obj.query(left,right,threshold);
 */