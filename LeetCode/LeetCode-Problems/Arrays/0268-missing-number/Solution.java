// class Solution {
//     public int missingNumber(int[] nums) {
//         int n=nums.length;
//         int exsum=n*(n+1)/2;
//         int sum=0;
//         for(int i=0;i<n;i++){
//             sum+=nums[i];
//         }return exsum-sum;
//     }
// }
class Solution {
    public int missingNumber(int[] nums) {
       int n=nums.length;
       int xor=n;
       for(int i=0;i<n;i++){
        xor^=i^nums[i];
       }return xor;
    }
}