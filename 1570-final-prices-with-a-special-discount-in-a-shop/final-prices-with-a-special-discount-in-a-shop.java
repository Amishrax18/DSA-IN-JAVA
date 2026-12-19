class Solution {
    public int[] finalPrices(int[] prices) {
        Deque<Integer> st= new ArrayDeque<>();
        
        
        for(int i=prices.length-1;i>=0;i--){
            int original=prices[i];
            while(st.size()>0 && st.peek()>original){
                st.pop();
            }
            if(!st.isEmpty()){
                prices[i]=original-st.peek();
            }
            
            st.push(original);
        }
        return prices;
    }
}