class Solution {
    public int thirdMax(int[] nums) {
        Set<Integer> set=new TreeSet<>();
        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
        }List<Integer> list=new ArrayList<>(set);
        int n=list.size();
        if(n>2){
        if(list.get(n-3)!=0){
          return list.get(n-3);
        }
        }else{
           return list.get(n-1);
        }return 0;
    }
}