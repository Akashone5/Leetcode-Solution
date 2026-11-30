class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
     Deque<Integer> de=new ArrayDeque<>();
     int times=0;
     for(int i=0;i<tickets.length;i++){
        de.addLast(i);
     }   
     while(!de.isEmpty()){
       int idx=de.pollFirst();
       tickets[idx]--;
       times++;
       if(idx==k&&tickets[idx]==0){
        return times;
       }
       if(tickets[idx]>0){
        de.addLast(idx);
       }
     }
     return times;
    }
}