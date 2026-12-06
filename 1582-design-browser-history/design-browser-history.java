class BrowserHistory {
    Deque<String> currHistory;
    Deque<String> forwardHistory;
    public BrowserHistory(String homepage) {
        currHistory=new ArrayDeque<>();
        forwardHistory=new ArrayDeque<>();

        //initiallty home page to rahega hi 
        currHistory.push(homepage);


    }
    
    public void visit(String url) {
        //visit krenge and forward history clear krenge
        currHistory.push(url);
        forwardHistory=new ArrayDeque<>();
    }
    
    public String back(int steps) {
        //agr home page pr hai then back kitni baar bhi kr lo usi oer rahenge

        while(steps>0){
            if(currHistory.size()>1){
                //ythen mai back kr sakta hoon
                String backTab=currHistory.pop();
                forwardHistory.push(backTab);
            }
            else{
                //back nhi kr sakta
                break;
            }
            steps--;
        }
        return currHistory.peek();
    }
    
    public String forward(int steps) {
        while(steps>0){
            if(forwardHistory.size()>0){
                //ythen mai back kr sakta hoon
                String forwardTab=forwardHistory.pop();
                currHistory.push(forwardTab);
            }
            else{
                break;
            }
            steps--;
        }
        return currHistory.peek();
    }
}

/**
 * Your BrowserHistory object will be instantiated and called as such:
 * BrowserHistory obj = new BrowserHistory(homepage);
 * obj.visit(url);
 * String param_2 = obj.back(steps);
 * String param_3 = obj.forward(steps);
 */