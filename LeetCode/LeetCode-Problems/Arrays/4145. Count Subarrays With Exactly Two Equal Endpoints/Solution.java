class Solution {
    public int countSubarrays(int[] nums) {
      HashMap<Integer,Integer> map=new HashMap<>();
      int n=nums.length;
        int count=0;
      for(int i=0;i<n;i++){
          if(map.containsKey(nums[i])){
              count++;
          }
          map.put(nums[i],i);
      }return count;
        //nums.length-set.size(),length-no.of distinct elements
    }
}
