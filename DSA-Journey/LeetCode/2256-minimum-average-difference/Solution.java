class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long[] prefix=new long[n];
        prefix[0]=nums[0]; 
        for(int i=1;i<n;i++){
            prefix[i]=prefix[i-1]+nums[i];
        }long absDiff=0;
        long min=Integer.MAX_VALUE;
        int index=0;
        for(int i=0;i<n;i++){
            if(i!=n-1){
            absDiff=(int)Math.abs((prefix[i]/(i+1))-((prefix[n-1]-prefix[i])/(n-i-1)));
            }else{
                absDiff=(int)Math.abs(prefix[i]/(i+1)-0);
            }
            if(absDiff<min){
               min=absDiff;
               index=i;
            }
        }return index;
    }
}