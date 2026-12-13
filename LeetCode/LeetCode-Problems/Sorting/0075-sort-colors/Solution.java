class Solution {
    public void sortColors(int[] nums) {
        int red=0,white=0,blue=0;
        int pos=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0){
                red++;
            }else if(nums[i]==1){
                white++;
            }else{
                blue++;
            }
        }for(int i=0;i<red;i++){
            nums[i]=0;
            pos++;
        }for(int i=0;i<white;i++){
            nums[pos]=1;
            pos++;
        }for(int i=0;i<blue;i++){
            nums[pos]=2;
            pos++;
        }
    }
}