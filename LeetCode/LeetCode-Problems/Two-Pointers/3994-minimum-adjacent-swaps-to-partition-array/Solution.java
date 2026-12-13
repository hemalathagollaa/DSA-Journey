class Solution {
    public int minAdjacentSwaps(int[] nums, int a, int b) {
        long swaps=0;
        long c1=0;
        long c2=0;
        long MOD=1000000007L;
       for(int num:nums){
           if(num<a){
               swaps+=(c1+c2);
           }else if(num<=b){
               swaps+=c2;
               c1++;
           }else{
               c2++;
           }
       } return (int)(swaps%MOD);
    }
}