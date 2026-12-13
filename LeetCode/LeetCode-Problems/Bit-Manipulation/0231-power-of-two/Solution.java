class Solution {
    public boolean isPowerOfTwo(int n) {
        if(n<0){
            return false;
        }
        else{int k=Integer.bitCount(n);
        if(k==1){
            return true;
        }return false;
        }
    }
}
/*class Solution {
    public boolean isPowerOfTwo(int n) {
        if(n <= 0) {
            return false;
        }
        while(n > 1) {
            if(n%2 != 0) {
                return false;
            }
            n = n / 2;
        }
        return true;
    }
} this is the solution of t c 0ms,i have done in gfg*/
