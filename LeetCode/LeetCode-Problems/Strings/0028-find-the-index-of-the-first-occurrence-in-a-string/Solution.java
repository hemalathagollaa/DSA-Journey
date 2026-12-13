class Solution {
    public int strStr(String haystack, String needle) {
        int k=needle.length();
        int left=0,right=0;
        int n=needle.length();
        int h=haystack.length();
        if(n>h){
            return -1;
        }
        while(right<=h-n){
            if(haystack.substring(right,right+n).equals(needle)){
                return right;
            }right++;
        }return -1;
    }
}