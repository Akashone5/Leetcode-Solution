class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
      int time=0;
        int kid=numChildren+1;
        while(kid>0){
            int ch=8;
            int ad=4;
            if(numAdults>=ad){
                numAdults-=ad;
            }
            else{
                ch+=(ad-numAdults);
                numAdults=0;
            }
            if(kid<=ch){
                return time;
            }
            else{
                kid-=ch;
            }
                time+=5;
            
        }
        return time;
    }
}