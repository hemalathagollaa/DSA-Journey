class Solution {
    public int[][] matrixBlockSum(int[][] mat, int k) {
        int m=mat.length;
        int n=mat[0].length;
        int[][] prefix=new int[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
             if(i==0 &&j==0){
                prefix[i][j]=mat[i][j];
             }else if(i==0){
                prefix[i][j]=prefix[i][j-1]+mat[i][j];
             }else if(j==0){
                prefix[i][j]=prefix[i-1][j]+mat[i][j];
             }else{
                prefix[i][j]=prefix[i-1][j]+prefix[i][j-1]+mat[i][j]-prefix[i-1][j-1];
             }
            }
        }
            int[][] ans=new int[m][n];
            for(int i=0;i<m;i++){
                for(int j=0;j<n;j++){
                    int r1=Math.max(i-k,0);
                    int r2=Math.min(i+k,m-1);
                    int c1=Math.max(j-k,0);
                    int c2=Math.min(j+k,n-1);
                    if(r1==0&&c1==0){
                      ans[i][j]=prefix[r2][c2];
                    }else if(r1==0){
                        ans[i][j]=prefix[r2][c2]-prefix[r2][c1-1];
                    }else if(c1==0){
                        ans[i][j]=prefix[r2][c2]-prefix[r1-1][c2];
                    }else{
                        ans[i][j]=prefix[r2][c2]-prefix[r1-1][c2]-prefix[r2][c1-1]+prefix[r1-1][c1-1];
                    }
                }
            }
        return ans;
    }
}