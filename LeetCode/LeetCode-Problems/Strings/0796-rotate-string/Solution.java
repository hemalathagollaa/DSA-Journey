class Solution {
    public boolean rotateString(String s, String goal) {
        // int n=goal.length();
        // if(s.length()!=n){
        //     return false;
        // }
        // String ss=s+s;
        // for(int i=0;i<ss.length()-n;i++){
        //     if(ss.substring(i,i+n).equals(goal)){
        //         return true;
        //     }
        // }return false;
        return s.length()==goal.length()&&(s+s).contains(goal);
    }
}