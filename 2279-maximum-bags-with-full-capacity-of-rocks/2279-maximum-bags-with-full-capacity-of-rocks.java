class Solution {
    public int maximumBags(int[] capacity, int[] rocks, int additionalRocks) {
        PriorityQueue<Integer> x = new PriorityQueue<>();
        for(int i = 0 ;i<rocks.length;i++){
               x.add(capacity[i]-rocks[i]);
        }
        int count = 0 ;
        while(!x.isEmpty() && additionalRocks - x.peek() >=0){
                    count ++;
                    additionalRocks -= x.peek();
                    x.remove();
        }
    return count ;
    }

}