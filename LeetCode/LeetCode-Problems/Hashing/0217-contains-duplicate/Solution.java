class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        boolean k=true;
        for(int i=0;i<nums.length;i++){
            k=set.add(nums[i]);
            if(k==false){
                return true;
            }
        }return false;
    }
}