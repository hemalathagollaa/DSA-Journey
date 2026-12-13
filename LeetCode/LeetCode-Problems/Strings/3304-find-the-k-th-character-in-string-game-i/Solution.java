class Solution {
    public char kthCharacter(int k) {
        //return (char)('a'+Integer.bitCount(k-1));
      StringBuilder sb=new StringBuilder("a");
      while(sb.length()<k){
        int n=sb.length();
        for(int i=0;i<n;i++){
        char next=(char)('a'+(sb.charAt(i)-'a'+1)%26);
        sb.append(next);
      }  
    }return sb.charAt(k-1);
    }
}