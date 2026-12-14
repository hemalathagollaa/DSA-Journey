class Solution {
    public int longestGoodSubsequence(int[] nums) {
        int n=nums.length;
        int count=0;
        while(n>0){
            if(n==3){
                count+=2;n=0;
            }else{
                n-=2;
                count++;
            }
        }return count;
    }
}
