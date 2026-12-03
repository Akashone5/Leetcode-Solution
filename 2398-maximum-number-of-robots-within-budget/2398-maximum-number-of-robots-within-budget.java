class Solution {
    public int maximumRobots(int[] chargeTimes, int[] runningCosts, long budget) {
        int n=chargeTimes.length;
        Deque<Integer> de=new ArrayDeque<>();
        int j=0;
        int max=0;
        long curr=0;
        for(int i=0;i<n;i++){
            while(!de.isEmpty()&&chargeTimes[de.peekLast()]<=chargeTimes[i]){
             de.pollLast();   
            }
            de.addLast(i);
            curr+=runningCosts[i];
            while(!de.isEmpty()&&chargeTimes[de.peekFirst()]+(long)(i-j+1)*curr>budget){
                if(de.peekFirst()==j){
                    de.pollFirst();
                }
                curr-=runningCosts[j];
                j++;
            }
            max=Math.max(max,i-j+1);
        }
        return max;
    }
}