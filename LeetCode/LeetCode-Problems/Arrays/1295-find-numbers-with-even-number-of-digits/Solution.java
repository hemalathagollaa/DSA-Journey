class Solution {
    public int findNumbers(int[] nums) {
        int n=nums.length;
        int count,ans=0;
        for(int i=0;i<n;i++){
            count=0;
            while(nums[i]>0){
               nums[i]=nums[i]/10;
               count++;
            }if(count%2==0){
               ans++;
            }
        }return ans;
    }
}
/*class Solution {
    public int findNumbers(int[] nums) {
        int ans = 0;

        for(int num: nums) {
            if(((int)(Math.log10(num) + 1) & 1) == 0) {
                ans++;
            }
        }

        return ans;
    }
}
optimized way*/