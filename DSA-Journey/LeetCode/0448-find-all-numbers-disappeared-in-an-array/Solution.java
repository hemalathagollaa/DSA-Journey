class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        int n=nums.length;
    HashSet<Integer> set=new HashSet<>();
    List<Integer> ll=new ArrayList<>();
    for(int i=0;i<n;i++){
       set.add(nums[i]);
    }
    for(int i=1;i<=n;i++){
       if(!set.contains(i)){
         ll.add(i);
       }
    }return ll;
    }
}