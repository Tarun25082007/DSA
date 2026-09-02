class MyStack {
 //7
    public MyStack() {
        
    }
 public Queue<Integer> y = new LinkedList<>(); 
    
    public void push(int x) {
        y.add(x);
        
       for (int i =0 ; i < y.size()-1 ; i ++){
            y.add(y.remove());
            
        }
        
    }
    
    public int pop() {
     return y.remove();
    }
    
    public int top() {
     return y.peek();
        
    }
    
    public boolean empty() {
        return y.isEmpty();
        
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */
