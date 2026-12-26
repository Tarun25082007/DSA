class FreqStack {
public HashMap<Integer,Integer> f ;
public HashMap<Integer,LinkedHashSet<Integer>> o;
public  TreeSet<Integer> q ;
    public FreqStack() {
    f = new HashMap<>();
    o = new HashMap<>();
    q = new TreeSet<>(Collections.reverseOrder());
    }
    
    public void push(int val) {
        f.put(val, f.getOrDefault(val, 0) + 1);
        int temp = f.get(val);
        if(!o.containsKey(temp)){
            
              o.put(temp, new LinkedHashSet<>());
    o.get(temp).add(val);
        }
        else{
  o.get(temp).add(val);
        }
        q.add(temp);
    }
    
    public int pop() {
        int x = o.get(q.first()).removeLast();
        if (o.get(q.first()).isEmpty()) {
    q.pollFirst();
}
f.put(x,f.get(x)-1);
        return x ; 



    }
}

/**
 * Your FreqStack object will be instantiated and called as such:
 * FreqStack obj = new FreqStack();
 * obj.push(val);
 * int param_2 = obj.pop();
 */