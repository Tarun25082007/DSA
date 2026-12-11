class Solution {
    public int minDeletions(String s) {
        int[] x = new int[26];
        int max = 0 ;
        for(int i = 0 ;i <s.length() ;i++)
{
    x[s.charAt(i)-'a']++;
    if(max < x[s.charAt(i)-'a']){
        max = x[s.charAt(i)-'a'];
    }}
    int[] y = new int[max+s.length()+1];
    for(int i = 0 ;i<x.length ;i++){
        if(x[i]>0){
            y[x[i]]++;
        }
    }
    int count = 0 ;
    for(int i = y.length -1 ;i>0;i--){
        if(y[i]>1){
            y[i-1] += y[i]-1;
            count+=y[i]-1;
        }
    }

  return count ;     
    }
}