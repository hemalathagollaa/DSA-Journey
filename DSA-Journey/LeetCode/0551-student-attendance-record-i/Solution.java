class Solution {
    public boolean checkRecord(String s) {
        int candidate='L',count=0,ab=0;
        
        for(char ch:s.toCharArray()){
            if(ch=='A'){
              ab++;
              if(count>0){
                count=0;
              }
            }
            else if(ch=='L'){
                count++;
            }
            else{
                if(count>0){
                    count=0;
                }
            
           
        }if(count>=3||ab>1){
           return false;
        }}return true;
    }
}