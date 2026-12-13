class Solution {
    public boolean canAliceWin(int n) {
         if(n<10){
            return false;
        }
        int i=10;
        int p=0;
        while(n>=i){
            n=n-i;
            i--;
            p++;
        }if(p%2!=0){
            return true;
        }else{
            return false;
        }
    }
}