class Solution {
    public int longestSubarray(int[] nums, int limit) {
      int n=nums.length;
      Deque<Integer> in=new ArrayDeque<>();
      Deque<Integer> de=new ArrayDeque<>();
      int i=0;
      int j=0;
      int max=Integer.MIN_VALUE;
     for(j=0;j<n;j++){
        while(!in.isEmpty()&&in.getLast()>nums[j]){
            in.removeLast();
        }
        while(!de.isEmpty()&&de.getLast()<nums[j]){
            de.removeLast();
        }
        in.addLast(nums[j]);
        de.addLast(nums[j]);
        while(de.getFirst()-in.getFirst()>limit){
            if(de.getFirst()==nums[i]){
                de.removeFirst();
            }
            if(in.getFirst()==nums[i]){
                in.removeFirst();
            }
            i++;
        }
        max=Math.max(max,j-i+1);
      }  
      return max;
    }
}