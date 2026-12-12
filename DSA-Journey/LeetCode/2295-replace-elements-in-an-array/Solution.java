class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) map.put(nums[i], i);
        for (int[] o : operations) {
            int i = map.get(o[0]);
            nums[i] = o[1];
            map.put(o[1], i);
        }
        return nums;
    }
}



// class Solution {
//     public int[] arrayChange(int[] nums, int[][] operations) {
//         int n=nums.length;
//         int m=operations.length;
//         HashMap<Integer,Integer> map=new HashMap<>();
//         for(int i=0;i<n;i++){
//             map.put(nums[i],i);
//         }
//         for(int i=0;i<m;i++){
//             int l=operations[i][0];
//             int r=operations[i][1];
//             int idx=map.get(l);
//             nums[idx]=r;
//             map.remove(l);
//             map.put(r,idx);
//         }
//         return nums;
//     }
// }