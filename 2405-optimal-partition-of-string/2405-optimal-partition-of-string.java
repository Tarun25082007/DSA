class Solution {
    public int partitionString(String s) {
        HashSet<Character> x = new HashSet<>();
        int count = 0 ;
        for(int i = 0;i<s.length();i++){
            if(x.contains(s.charAt(i))){
                x.clear();
                x.add(s.charAt(i));
            count ++;
            }
            else{
                 x.add(s.charAt(i));
            }

        }
        return ++count;
    }
}