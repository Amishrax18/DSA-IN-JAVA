class CustomStack {
    Deque<Integer> st=new ArrayDeque<>();
    int maxSize;
    public CustomStack(int maxSize) {
        this.maxSize = maxSize;
    }
    
    public void push(int x) {
         if(st.size()<maxSize){
            st.push(x);
        }
        
    }
    
    public int pop() {
        if(!st.isEmpty()){
            return st.pop();
        }
        else{
            return -1;
        }
    }
    
    public void increment(int k, int val) {
        Deque<Integer> temp = new ArrayDeque<>();
        int count = st.size() - k;
        while (count>0) {
            temp.push(st.pop());
            count--;
        }
        while (!st.isEmpty()) {
            temp.push(st.pop() + val);
            
            }
        while (!temp.isEmpty()) {
            st.push(temp.pop());
        }

    }
}

/**
 * Your CustomStack object will be instantiated and called as such:
 * CustomStack obj = new CustomStack(maxSize);
 * obj.push(x);
 * int param_2 = obj.pop();
 * obj.increment(k,val);
 */