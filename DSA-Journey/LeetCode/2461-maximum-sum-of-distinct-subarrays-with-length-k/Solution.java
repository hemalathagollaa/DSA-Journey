class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        int left=0,right=0;
        long sum=0,max=0;
        HashSet<Integer> set=new HashSet<>();
        while(right<nums.length){
            while(set.contains(nums[right])){
                sum-=nums[left];
                set.remove(nums[left]);
                left++;
            } sum+=nums[right];
            set.add(nums[right]);
            if(right-left+1==k){
                max=Math.max(max,sum);
                sum-=nums[left];
                set.remove(nums[left]);
                left++;
            }
           right++;
        }return max;
    }
}