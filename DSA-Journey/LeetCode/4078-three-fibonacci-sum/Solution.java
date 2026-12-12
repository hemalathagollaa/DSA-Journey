class Solution {
    public boolean threeFibonacciSum(int n) {
        if(n%2!=0){
            return false;
        }
        int target=n/2;
        if(target==0||target==1){
            return true;
        }
        long a=0;
        long b=1;
        while(b<target){
            long next=a+b;
            a=b;
            b=next;
        }
        return b==target;
    }
}