class MyQueue {
    Deque<Integer> st=new ArrayDeque<>();
    Deque<Integer> helper=new ArrayDeque<>();

    public MyQueue() {
        
    }
    
    public void push(int x) {
        while(st.size()>0){
            helper.push(st.pop());

        }
        st.push(x);
        while(helper.size()>0){
            st.push(helper.pop());
            }
    }
    
    public int pop() {
        return st.pop();
        //O(1)
    }
    
    public int peek() {
        return st.peek();
        //O(1)
    }
    
    public boolean empty() {
        return (st.size()==0);

    }
}

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */