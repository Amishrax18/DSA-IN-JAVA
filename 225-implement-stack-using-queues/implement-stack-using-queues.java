class MyStack {
    Queue<Integer> q= new LinkedList<>();

    public MyStack() {
        
    }
    
    // public void push(int x) {
    //     q.add(x);
    //     //O(1)
    // }
    
    // public int pop() {
    //     //isme O(n) tme lagega
    //     int n=q.size();
    //     for(int i=1;i<=n-1;i++){
    //         q.add(q.remove());
    //     }
    //     int removedEle=q.remove();
    //     return removedEle;
    // }
    
    // public int top() {
    //     int n=q.size();
    //     for(int i=1;i<=n-1;i++){
    //         q.add(q.remove());
    //     }
    //     int frontOfStack=q.peek();
    //     q.add(q.remove());
    //     return frontOfStack;
    // }

    //pop efficient approacg----
    public void push(int x) {
        q.add(x);
        for(int i=1;i<=q.size()-1;i++){
            q.add(q.remove());
        }
    }
    
    public int pop() {
        int stackTop=q.remove();
        return stackTop;
    }
    
    public int top() {
        int stackTop=q.peek();
        return stackTop;
    }
    
    public boolean empty() {
        return (q.size()==0);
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