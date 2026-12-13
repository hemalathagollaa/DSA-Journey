class Solution {
    public int minMoves2(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length;
        int median=nums[0];
        if(n%2!=0){
            median=nums[(n-1)/2];
        }else{
            median=nums[n/2];
        }int sum=0;
        int count=0;
        for(int i=0;i<n;i++){
                count+=Math.abs(nums[i]-median); 
        }return count;
    }
}