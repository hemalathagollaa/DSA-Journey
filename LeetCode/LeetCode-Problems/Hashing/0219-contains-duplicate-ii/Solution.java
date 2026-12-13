class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(map.containsKey(nums[i])){
                int j=map.get(nums[i]);
                map.put(nums[i],i);
                if(Math.abs(j-i)<=k){
                    return true;
                }else{
                    continue;
                }
            }else{
                map.put(nums[i],i);
            }
        }return false;
    }
}