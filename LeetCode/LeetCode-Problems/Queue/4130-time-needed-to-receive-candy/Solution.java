class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        numChildren=numChildren+1;
        int candies=0,time=0;
        while(numChildren>0){
            if(numAdults<4){
                candies=4-numAdults;
                numAdults=0;
            }else{
                numAdults-=4;
            }
            numChildren-=8+candies;
            time+=5;
        }return time-5;
    }
}