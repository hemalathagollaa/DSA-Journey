class Solution {
    public boolean checkPerfectNumber(int num) {
        int sum=0;
        int temp=num;
        for(int i=1;i<=num/2;i++){
            if(num%i==0){
                sum+=i;
            }
        }return sum==temp;
    }
}// There are only 5 perfect numbers that fit inside a standard 32-bit integer
        //return n == 6 || n == 28 || n == 496 || n == 8128 || n == 33550336;
