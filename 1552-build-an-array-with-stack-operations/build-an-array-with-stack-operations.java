import java.util.*;

class Solution {
    public List<String> buildArray(int[] target, int n) {
        Deque<Integer> st= new ArrayDeque<>();
        List<String> ans= new ArrayList<>();
        int i=0;
        for(int num=1;num<=n;num++){
            st.push(num);
            ans.add("Push");
            if(num==target[i]){
                i++;
            }
            else{
                st.pop();
                ans.add("Pop");
            }
            if(i==target.length){
                break;
            }
        }
        return ans;
    }
}