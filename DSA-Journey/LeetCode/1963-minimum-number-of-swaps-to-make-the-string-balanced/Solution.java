class Solution {
    public int minSwaps(String s) {
        // int count=0,ans=0;
        // for(char ch:s.toCharArray()){
        //     if(ch=='['){
        //         count++;
        //     }else{
        //         if(count>0){
        //             count--;
        //         }else{
        //            ans++;
        //         }
        //     }
        // }int val=ans+count;
        // if(val==0){
        //     return 0;
        // }
        // int n=val/2;
        // if(n%2!=0){
        //     return n/2+1;
        // }else{
        //     return n/2;
        // }
        int count=0;
        for(char ch:s.toCharArray()){
            if(ch=='['){
                count++;
            }else{
                if(count>0){
                    count--;
                }
            }
        }return (count+1)/2;
    }
}