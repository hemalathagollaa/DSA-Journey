class Solution {
    public boolean stoneGame(int[] piles) {
        /*int oddsum=0;
        int evensum=0;
        for(int i=0;i<piles.length;i++){
            if(i%2!=0){
                evensum+=piles[i];
            }else{
                oddsum+=piles[i];
            }
        }if(evensum>oddsum){
            return true;
        }else if(oddsum>evensum){
            return true;
        }else{
            return false;
        }*/
        return true;
        //bsz they say no ties allowed bcz even of no of piles so alice always go with large one as he will be the one who picks first 
        //if the follow up questions were asked we should use 2d dp /min max (for odd no of piles)
    }
}