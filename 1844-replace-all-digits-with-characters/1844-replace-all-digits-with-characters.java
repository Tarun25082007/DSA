class Solution {
    public String replaceDigits(String s) {
        StringBuilder x = new StringBuilder();
        for(int i = 0 ;i<s.length();i++){
            if(i%2 != 0){
                  x.append((char)((int)s.charAt(i-1) + s.charAt(i)-'0'));
            }
            else {
                x.append(s.charAt(i));
            }

        }
        return String.valueOf(x);
    }
}