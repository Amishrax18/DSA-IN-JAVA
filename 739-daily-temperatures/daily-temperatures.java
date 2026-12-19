class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Deque<Integer> st=new ArrayDeque<>();
        int[] ans=new int[temperatures.length];
        for(int i=temperatures.length-1;i>=0;i--){
            while(st.size()>0 && temperatures[st.peek()]<=temperatures[i]){
                st.pop();
            }
            if(st.isEmpty()){
                ans[i]=0;
            }
            else{
                //stack is not empty
                //stack ke uper wala index warmer index hoga
                ans[i]=st.peek()-i;
            }
            st.push(i);

        }
        return ans;

        ///brute force approach me hum aaray se kr sakte hai bas usme tc o(n2 ) aa jaayegi
        
    }
}