class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        //nums2 me jitne bhi elements hai unke next greater nikal ke 1 map me store kr denge then 

        Deque<Integer> st= new ArrayDeque<>();
        HashMap<Integer,Integer> map= new HashMap<>();
        for(int i=nums2.length-1;i>=0;i--){
            while(st.size()>0 && st.peek()<=nums2[i]){
                st.pop();
            }
            if(st.isEmpty()){
                //store kr do nums2[i] ki value -1
                //element ke right me koi next greater ele nhi mila
                map.put(nums2[i],-1);
            }
            else{
                //nums2[i] ki value st.peek() hai wo store kr do
                map.put(nums2[i],st.peek());
            }
            st.push(nums2[i]);
        }
        //yaha pr nums1 me jaake dekh lo jo value ho uski corresponding map me jo value hogi wahi uski next greater value hai
        int[] ans= new int[nums1.length];

        for(int i=0;i<nums1.length;i++){
            ans[i]=map.get(nums1[i]);

        }
        return ans;
    }
}