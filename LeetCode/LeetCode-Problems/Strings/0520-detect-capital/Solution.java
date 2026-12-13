class Solution {
    public boolean detectCapitalUse(String word) {
        int n=word.length();
        int count=0;
        int first=0;
        if(Character.isUpperCase(word.charAt(0))){
              first++;
            }
        for(char ch:word.toCharArray()){
            
            if(Character.isUpperCase(ch)){
              count++;
            }
        }if(count==n||(first==1&&count==1)||count==0){
            return true;
        }return false;
    }
}