class Solution {
    public String removeStars(String s) {
        Deque<Character> x = new ArrayDeque<>();  
        for(int i =0 ; i<s.length();i++){
            if(s.charAt(i) == '*'){
                    x.removeLast();
            }
            else{
            x.add(s.charAt(i));
        }
        }
        StringBuilder m = new StringBuilder();
        while(x.size() != 0)
            m.append(x.remove());
        
        return String.valueOf(m);
    }
}