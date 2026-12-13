class Solution {
    public int[] simulateArray(int[] nums, int k) {
       int n=nums.length;
       int[] curr=nums;
        for(int s=0;s<k;s++){
            int[] updated=new int[n];
            for(int i=0;i<n;i++){
                int res=0;
                if(i>0&&curr[i]>curr[i-1]){
                    res++;
                }if(i<n-1&&curr[i]<=curr[i+1]){
                    res--;
                }
            updated[i]=curr[i]+res;
        }curr=updated;
        }return curr;
    }
}