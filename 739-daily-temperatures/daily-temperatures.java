class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] ans = new int[temperatures.length];
        Deque<Integer> st=new ArrayDeque<>();
        for(int i=0;i<temperatures.length;i++){
            while(!st.isEmpty() && temperatures[i]> temperatures[st.peek()]){
                int previousDay=st.pop();
                ans[previousDay]=i-previousDay;
            }
            //after all this popping meko mujhe current temp to insert krna hi hai
            st.push(i);
        }
        return ans;
    }
}