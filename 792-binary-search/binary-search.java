class Solution {

    public int helper(int[] nums,int target,int low, int high){
        if(low>high){
            return -1;
        }

        int mid=low+(high-low)/2;
        if(nums[mid]==target){
            return mid;
        }
        else if(nums[mid]>target){
            return helper(nums,target,low,mid-1);
        }
        else{
            return helper(nums,target,mid+1,high);
        }
    }
    public int search(int[] nums, int target) {

        int n=nums.length-1;
        return helper(nums,target,0,n);




        // int n=nums.length;
        // int s=0;
        // int e=n-1;
        // while(s<=e){
        //     int mid=s+(e-s)/2;
        //     if(nums[mid]==target){
        //         return mid;

        //     }
        //     else if(nums[mid]>target){
        //         e=mid-1;
        //         }
        //     else{
        //         s=mid+1;
        //     }
        // }
        // return -1;
        
    }
}