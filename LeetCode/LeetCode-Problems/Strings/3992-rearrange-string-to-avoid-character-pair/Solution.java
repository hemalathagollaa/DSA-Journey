class Solution {
    public String rearrangeString(String s, char x, char y) {
        StringBuilder ys=new StringBuilder();
        StringBuilder xs=new StringBuilder();
        StringBuilder r=new StringBuilder();
        for(char ch:s.toCharArray()){
            if(ch==y){
                ys.append(ch);
            }else if(ch==x){
                xs.append(ch);
            }else{
                r.append(ch);
            }
        }return ys.toString()+r.toString()+xs.toString();
    }
}