class Solution {
    public int maxWidthRamp(int[] nums) {
        Deque<Integer> st= new ArrayDeque<>();

        //decreasng values ke indices store krr ahe hai
        for(int i=0;i<nums.length;i++){
            if(st.isEmpty() || nums[st.peek()]> nums[i] ){
                st.push(i);
            }
        }
        int ans=0;
    //second pass-
        for(int j=nums.length-1;j>=0;j--){
            while(!st.isEmpty() && nums[st.peek()]<=nums[j]){
                ans=Math.max(ans,j-st.pop());
            }
        }
        return ans;
    }
}