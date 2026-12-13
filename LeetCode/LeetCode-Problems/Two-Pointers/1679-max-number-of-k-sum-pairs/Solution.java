class Solution {
    public int maxOperations(int[] nums, int k) {
        Arrays.sort(nums);
        int i=0;
        int j=nums.length-1;
        int count=0;
        while(i<j){
            if(nums[i]+nums[j]==k){
                count++;
                i++;
                j--;
            }else if(nums[i]+nums[j]<k){
                i++;
            }else{
                j--;
            }
        }return count;
    //    int n=nums.length;
    //    int count=0;
    //    HashMap<Integer,Integer> map=new HashMap<>();
    //    for(int i=0;i<n;i++){
    //     if(map.isEmpty()){
    //         map.put(k-nums[i],map.getOrDefault(k-nums[i],0)+1);
    //     }else{
    //         if(map.containsKey(nums[i])){
    //             map.put(nums[i],map.getOrDefault(nums[i],0)-1);
    //             if(map.get(nums[i])==0){
    //                 map.remove(nums[i]);
    //             }
    //             count++;
    //         }else{
    //             map.put(k-nums[i],map.getOrDefault(k-nums[i],0)+1);
    //         }
    //     }
    //    }return count;
    }
}