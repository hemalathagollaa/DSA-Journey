class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n=nums.length;
        int left=0;
        int len=0,sum=0;
        int minLen=Integer.MAX_VALUE;
        for(int right=0;right<n;right++){
            sum+=nums[right];
            while(sum>=target){
                len=right-left+1;
                minLen=Math.min(len,minLen);
                sum-=nums[left];
                left++;
            }
        }return minLen==Integer.MAX_VALUE?0:minLen;
    }
}