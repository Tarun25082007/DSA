class Solution {
    public int minSetSize(int[] arr) {
             HashMap<Integer,Integer> y = new HashMap<>();
             for(int i = 0 ;i<arr.length;i++){
                y.put(arr[i],y.getOrDefault(arr[i],0)+1);
             }
             PriorityQueue<Integer> x = new PriorityQueue<>(Comparator.reverseOrder());
             HashSet<Integer> m = new HashSet<>();
             for(int i = 0 ;i<arr.length ;i++){
                      if(!m.contains(arr[i])){
                               x.add(y.get(arr[i])); 
                      }
                      m.add(arr[i]);
             }
             int c = 0 ;
             int temp =0;
             while(!x.isEmpty()){
                         temp += x.poll();
                         c++;
                         if(temp >= arr.length/2){
                            return c;
                         }
             }

 return c ;
    }
}