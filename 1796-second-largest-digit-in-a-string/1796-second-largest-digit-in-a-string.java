class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int smax = -1;
        for(int i = 0 ;i<s.length();i++){
            if(s.charAt(i) <= '9'){
                if(max == -1){
                    max = s.charAt(i)-'0';
                }
                else {
                    if(s.charAt(i) - '0'> max){
                        smax = max ;
                          max = s.charAt(i)-'0';
                    }
                    else  if(s.charAt(i) - '0'> smax && s.charAt(i) - '0' != max){
                          smax = s.charAt(i)-'0';
                    }
                }
            }
        }

return smax ;
    }
}