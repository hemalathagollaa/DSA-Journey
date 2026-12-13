class Solution {
    public int mySqrt(int x) {
        //int res=(int)Math.pow(x,0.5);
        //return res;
        int l=0,r=x;
        
        while(l<=r){
            int mid =l+(r-l)/2;
            long num=(long)mid*mid;
            if(num==x){
                return mid;

            }else if(num<x){
                
                l=mid+1;
            }else{
               
                r=mid-1;
            }
        
        
        }return r;

    }
}