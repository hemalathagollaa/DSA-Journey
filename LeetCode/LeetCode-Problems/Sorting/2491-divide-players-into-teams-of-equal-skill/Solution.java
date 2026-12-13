class Solution {
    public long dividePlayers(int[] skill) {
        Arrays.sort(skill);
        long sum=0;
        int left=0;
        int right=skill.length-1;
        int res=skill[left]+skill[right];
        while(left<right){
            if(skill[left]+skill[right]!=res){
                return -1;
            }
            sum+=(long)skill[left]*skill[right];
            left++;
            right--;
        }return sum;
    }
}