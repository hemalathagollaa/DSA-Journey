class Solution {
    public int removeDuplicates(int[] nums) {
        int n=nums.length;
        int pos=1;
        if(n==0){
            return 0;
        }

        for(int i=1;i<n;i++){
            if(nums[i]!=nums[pos-1]){
                nums[pos]=nums[i];
                pos++;
            }

        }return pos;
    }
}