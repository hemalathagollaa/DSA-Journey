class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder sb=new StringBuilder();
        for(char ch:s.toCharArray()){
            if(Character.isLetter(ch)||Character.isDigit(ch)){
                if(Character.isUpperCase(ch)){
                   sb.append(Character.toLowerCase(ch));
                }else{
                    sb.append(ch);
                }
            }
        }
        
        int left=0,right=sb.length()-1;
        while(left<right){
        if(sb.charAt(left)!=sb.charAt(right)){
              return false;
        }
        left++;
        right--;
        }return true;
    }
}