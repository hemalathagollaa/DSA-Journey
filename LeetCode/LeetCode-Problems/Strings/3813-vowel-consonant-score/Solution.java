class Solution {
    public int vowelConsonantScore(String s) {
        int v=0,c=0;
        for(char ch:s.toCharArray()){
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                v++;
            }else if(ch==' '||Character.isDigit(ch)){
                continue;
            }else{
                c++;
            }
        }if(c>0){
            int score=(int)Math.floor(v/c);
            return score;
        }return 0;
    }
}