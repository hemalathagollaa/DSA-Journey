class Solution {
    public long maxAlternatingSum(int[] nums) {
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(nums[i]<0){
                nums[i]=-nums[i];
            }
        }
        Arrays.sort(nums);
        long sum=0;
        int k=0;
        int j=n-1;
        for(int i=0;i<n;i++){
          if (i % 2 == 0) {
                sum += (long) nums[j] * nums[j];
                j--;
            } else {
                sum -= (long) nums[k] * nums[k];
                k++;
            }
        }return sum;
    }
}