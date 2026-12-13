class Solution {
    public int[] sortedSquares(int[] nums) {
        int n=nums.length;
        // for(int i=0;i<n;i++){
        //     nums[i]=nums[i]*nums[i];
        // }Arrays.sort(nums);
        // return nums;
        int left=0;
        int right=n-1;
        int[] arr=new int[n];
        int k=n-1;
        while(left<=right){
            int leftSqu=nums[left]*nums[left];
            int rightSqu=nums[right]*nums[right];
            if(leftSqu>rightSqu){
                arr[k--]=leftSqu;
                left++;
            }else{
                arr[k--]=rightSqu;
                right--;
            }
        }
        return arr;
    }
}