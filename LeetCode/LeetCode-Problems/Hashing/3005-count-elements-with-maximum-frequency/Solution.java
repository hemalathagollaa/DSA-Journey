class Solution {
    public int maxFrequencyElements(int[] nums) {
        int n=nums.length;
        int max=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<n;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
            max=Math.max(map.get(nums[i]),max);
        }
        int count=0;
        for(int i=0;i<n;i++){
            if(map.get(nums[i])==max){
                count++;
            }
        }
      return count;
    }
}