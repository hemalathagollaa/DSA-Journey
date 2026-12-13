class Solution {
    public int countCommas(int n) {
        int count=0;
        int p=n;
        while(n!=0){
            count++;
            n/=10;
        }
        if(count<4){
            return 0;
        }else if(count>3&&count<7){
            return p-999;
        }else{
            int sum=p-9999+p-999;
            return sum;
        }
    }
}