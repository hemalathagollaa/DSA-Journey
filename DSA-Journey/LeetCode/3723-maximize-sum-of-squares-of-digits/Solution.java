class Solution {
    public String maxSumOfSquares(int num, int sum) {
        StringBuilder sb=new StringBuilder();
       for(int i=9;i>=0;i--){
          while(sum-i>=0&&num>0){
             num--;
             sum=sum-i;
             sb.append(i);
          }
       }if(sum!=0||num>0){
         return "";
       }
       return sb.toString(); 
    }
}