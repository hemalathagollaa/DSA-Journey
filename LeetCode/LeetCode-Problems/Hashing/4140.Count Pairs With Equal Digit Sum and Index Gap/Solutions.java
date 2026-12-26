class Solution {
    static int digitSum(int num){
        int sum=0;
        while(num>0){
             sum+=num%10;
            num=num/10;
        }return sum;
    }
    public long countPairs(int[] nums, int d) {
        int n=nums.length;
        if(n<=d){
            return 0;
        }
        HashMap<Integer,Integer> map=new HashMap<>(); 
        long pairs=0;
        for(int j=d;j<n;j++){
            int m=digitSum(nums[j-d]);
            map.put(m,map.getOrDefault(m,0)+1);

            int c=digitSum(nums[j]);
            pairs+=map.getOrDefault(c,0);
        }
        return pairs;
    }
}
