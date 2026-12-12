class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int n=matrix.length;
        int m=matrix[0].length;
        int row=0;
        int col=m-1;
        while(row<n&&col>=0){
            int cur=matrix[row][col];
            if(cur==target){
                return true;
            }else if(cur>target){
                col--;
            }else{
                row++;
            }
        }return false;
    }
}