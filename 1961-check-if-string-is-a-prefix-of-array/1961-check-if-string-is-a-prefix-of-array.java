class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0 ;
        int temp = 0 ;
        for(int j = 0 ; j<words.length && i<s.length() ;j++)
        {
temp  = i;
            for(int k = 0 ; k<words[j].length() && i<s.length() ;k++,i++){
                if(s.charAt(i) != words[j].charAt(k) || words[j].length() > s.length()-temp){
                    return false;
                }
                      
            }
        }
         if(i != s.length()){
                        return false ;
                       }
        return true ;
    }
}