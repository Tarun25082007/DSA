class Solution {
    public int minSteps(String s, String t) {
        int[] x = new int[26];
        int[] y = new int[26];
        for(int i= 0 ; i<s.length();i++){
            x[s.charAt(i)-'a']++;
               y[t.charAt(i)-'a']++;
        }
        int count = 0;
        for(int i = 0 ;i<x.length ;i++){
            count += Math.abs(x[i] - y[i]);
        }
        return (count%2 == 0 )? count/2:(count+1)/2;
    }
}