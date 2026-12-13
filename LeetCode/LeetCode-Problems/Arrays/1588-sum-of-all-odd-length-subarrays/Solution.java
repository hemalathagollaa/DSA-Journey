class Solution {
    public int sumOddLengthSubarrays(int[] arr) {
        // int n=arr.length;
        // int res=0;
        // for(int i=1;i<=n;i++){
        //     if(i%2!=0){
        //         int sum=0;
        //         int left=0;
        //         for(int right=0;right<n;right++){
        //             sum+=arr[right];
        //             if(right-left+1==i){
        //                 res+=sum;
        //                 sum-=arr[left];
        //                 left++;
        //             }
        //         }
        //     }
        // }return res;
        
        int n = arr.length;
        int sum = 0;

        for (int i = 0; i < n; i++) {
            int total = (i + 1) * (n - i);
            int odd = (total + 1) / 2;

            sum += arr[i] * odd;
        }

        return sum;
        //this is the optimal approach 
    }
}