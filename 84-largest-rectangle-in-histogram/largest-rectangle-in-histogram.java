class Solution {

    public static void findPreviousSmallerIndex(int[] heights,int[] prev ){

        Deque<Integer> st=new ArrayDeque<>();
        for(int i=0;i<heights.length;i++){
            int currIndex=i;
            while(!st.isEmpty() && heights[st.peek()]>=heights[currIndex]){
                st.pop();
            }
            if(st.isEmpty()){
                prev[i]=-1;
            }
            else{
                prev[i]=st.peek();
            }
            st.push(i);
        }
       
    }
    public static void findnextSmallerIndex(int[] heights,int[] next ){

        Deque<Integer> st=new ArrayDeque<>();
        int n=heights.length;
        for(int i=n-1;i>=0;i--){
            int currIndex=i;
            while(!st.isEmpty() && heights[st.peek()]>=heights[currIndex]){
                st.pop();
            }
            if(st.isEmpty()){
                next[i]=n;
            }
            else{
                next[i]=st.peek();
            }
            st.push(i);
        }
    }
    public int largestRectangleArea(int[] heights) {
        if(heights.length==1){
            return heights[0];
        }
        int[] prev= new int[heights.length];
        int[] next= new int[heights.length];

        findPreviousSmallerIndex(heights,prev);
        findnextSmallerIndex(heights,next);

        int maxArea=-1;
        for(int i=0;i<heights.length;i++){
            int height=heights[i];
            int breadth=next[i]-prev[i]-1;
            int area=height*breadth;
            maxArea=Math.max(maxArea,area);
        }
        return maxArea;
    }
}