class Solution {
    public int sumCounts(List<Integer> nums) {
        int[] num=new int[nums.size()];
        for(int i=0;i<nums.size();i++){
           num[i]=nums.get(i);
        }
        int n= num.length;
        int sum=0;
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                set.add(num[j]);
                int s=set.size();
                sum+=s*s;
            }set.clear();
        }return sum;
    }
}