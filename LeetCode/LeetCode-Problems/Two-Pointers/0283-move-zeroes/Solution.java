class Solution {
    public void moveZeroes(int[] arr) {
        int n=arr.length;
        int k=0;
        int[] res=new int[n];
        for(int i=0;i<n;i++){
            if(arr[i]!=0){
                res[k]=arr[i];
                k++;
            }
        }for(int i=0;i<n;i++){
            arr[i]=res[i];
        }
    }
}