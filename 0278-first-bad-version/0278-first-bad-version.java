/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int i = 1 ;int j = n;int mid ;
        while(true){
            mid = i+((j-i)/2);
            if(!isBadVersion(mid)){
               if(isBadVersion(mid+1)){
                return mid+1;
               }
               else {

                i = mid ;
               }
            }
            else {
                if(mid == 1 ){
                    return 1;
                }
                j = mid ;
            }

        }
    }
}