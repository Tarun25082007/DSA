class Solution {
    public String decryptMessage(String s) {
        //shift by 26 is same char 
        char[] x = new char[26];
        for(int i = 0 ;i<x.length ;i++){
            x[i] = (char)('a' + i) ;
        }
        StringBuilder z = new StringBuilder();
        int i = 0;
        int j = -1 ;
        int k =0;
        while(i<s.length()){
           while(s.charAt(i) != '#'){
            if(j == -1){
                j = i ;
            }
               i++;
           }
            i++;
            while(i<s.length() && s.charAt(i)!=' '){
            if(k==0){
                k = s.charAt(i) - '0';
            }
            else{
                k = k*10 + ( s.charAt(i)- '0');
            }
        i++;}

            
             while( j<s.length() && s.charAt(j) != '#')
             {
                 k = k%26;
                 if(s.charAt(j) - 'a' - k  < 0){
                     z.append(x[s.charAt(j) - 'a' - k  + 26 ]);
                 }
                 else{
                      z.append(x[s.charAt(j) - 'a' - k ]);
                 }

                 j++;
             }
            
               i++;
            j =-1 ;
            k=0;
            if(i<s.length())
            z.append(" ");
        }
        return String.valueOf(z);  
    }
}
