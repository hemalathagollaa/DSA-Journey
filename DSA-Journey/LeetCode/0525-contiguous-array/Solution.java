class Solution {
    public int findMaxLength(int[] nums) {
      HashMap<Integer,Integer> map=new HashMap<>();
      map.put(0,0);
      int sum=0;
      int count=0;
      int max=0;
      for(int i=0;i<nums.length;i++){
        if(nums[i]==0){
            sum-=1;
        }else{
            sum+=1;
        }
        if(map.containsKey(sum)){
            count=(i+1)-map.get(sum);
            max=Math.max(count,max);
        }else{
            map.put(sum,i+1);
        }
      }return max;
    }
}