class Solution {
    static int firstOcc(int[] nums,int target){
       int l=0, r=nums.length-1; 
       int res1=-1;
       while(l<=r){
        int mid=l+(r-l)/2;
        if(nums[mid]==target){
            res1=mid;
            r=mid-1;
        }else if(nums[mid]<target){
            l=mid+1;
        }else{
            r=mid-1;
        }
       }return res1;
    }
    static int lastOcc(int[] nums,int target){
       int l=0, r=nums.length-1; 
       int res2=-1;
       while(l<=r){
        int mid=l+(r-l)/2;
        if(nums[mid]==target){
            res2=mid;
            l=mid+1;
        }else if(nums[mid]<target){
            l=mid+1;
        }else{
            r=mid-1;
        }
       }return res2;
    }
    public int[] searchRange(int[] nums, int target) {
        int[] res={firstOcc(nums,target),lastOcc(nums,target)};
        return res;
    }
}