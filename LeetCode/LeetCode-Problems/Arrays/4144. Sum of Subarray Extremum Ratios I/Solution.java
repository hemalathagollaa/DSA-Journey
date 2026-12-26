class Solution {
    public double extremumRatioSum(int[] arr) {
        int n=arr.length;
        double sum=0;
        for(int i=0;i<n;i++){
            int min=Integer.MAX_VALUE;
            int max=Integer.MIN_VALUE;
            for(int j=i;j<n;j++){
                max=Math.max(arr[j],max);
                min=Math.min(arr[j],min);
                sum+=(double)max/min;
            }
        }return sum;
        
    }
}
