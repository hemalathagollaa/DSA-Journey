class Solution {
    static boolean isPalindrome(String res){
        int left=0,right=res.length()-1;
        while(left<right){
            if(res.charAt(left)!=res.charAt(right)){
                return false;
            }else{
                left++;
                right--;
            }
        }return true;
    }
    public String longestPalindrome(String s) {
        int max=0;
        String Result="";
            for(int left=0;left<s.length();left++){
                for(int right=left;right<s.length();right++){
                    String res=s.substring(left,right+1);
                    if(isPalindrome(res)){
                        if(res.length()>max){
                            max=res.length();
                            Result=res;
                        }
                    }
                }
            }
        return Result;
    }
}