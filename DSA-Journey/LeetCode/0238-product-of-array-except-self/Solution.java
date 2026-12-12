class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n=nums.length;
        int pref[]=new int[n];
        int prod=1;
        boolean iszero=false;
        int zeros=0;
        for(int i=0;i<n;i++){
            if(nums[i]!=0){
            prod*=nums[i];
            }else{
                iszero=true;
                zeros++;
            }
        }
        for(int i=0;i<n;i++){
            if(zeros>1){
                pref[i]=0;
            }else{
            if(!iszero){
            pref[i]=prod/nums[i];
            }else{
                if(nums[i]!=0){
                    pref[i]=0;
                }else{
                    pref[i]=prod;
                }
            }
            }
        }
        return pref;
    }
}