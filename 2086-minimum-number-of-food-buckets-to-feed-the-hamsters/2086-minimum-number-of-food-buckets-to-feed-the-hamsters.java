class Solution {
    public int minimumBuckets(String hamsters) {
        int count = 0 ;
        int prev = 0 ;
        int next = 0 ;
        int curr = 0 ;
        int buc = -1 ;
        for (int i = 0 ;i<hamsters.length()-1;i++){
            if(hamsters.charAt(i) == 'H'){
                curr = i;
                next = curr +1;
                prev = curr -1;
            }
            else {
                continue ;
            }
            if(prev <0){
                if(hamsters.charAt(next) == 'H'){
                           return -1 ;
                }
                else {
                    buc = next;
                    count ++; 
                }
            }
            else{
                if(prev != buc  ){
                if(hamsters.charAt(next)!= 'H' ){
                    buc = next ;
                    count ++;
                }
                else if(hamsters.charAt(prev)!= 'H'){
                    buc = prev;
                    count ++;
                }
                else {
                    return -1;
                }

                }
            }
        }
        curr = hamsters.length()-1;
                next = curr +1;
                prev = curr -1;
                if(hamsters.charAt(curr) == 'H'){
                    if(prev >= 0 && hamsters.charAt(prev)== 'H' ){
                        return -1;
                    }
                    else if(prev>=0 && prev!=buc){
                        count++;
                    }
                }
               if(count == 0 ){
                for(int i = 0 ;i<hamsters.length() ;i++){
                    if(hamsters.charAt(i)=='H'){
                        return -1;
                    }
                }
               }
                if(count <0 ){
                    return -1;
                }
                return count;




    }
}