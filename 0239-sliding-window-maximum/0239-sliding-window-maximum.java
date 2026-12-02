class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
    Deque<Integer> de=new ArrayDeque<>();
    TreeMap<Integer,Integer> map=new TreeMap<>();
    int max=Integer.MIN_VALUE;
      int n=nums.length;
      int p=0;
      int arr[]=new int[n-k+1];
      for(int i=0;i<k;i++){
        map.put(nums[i],map.getOrDefault(nums[i],0)+1);
      }
      max=Math.max(max,map.lastEntry().getKey());
      de.addLast(max);
      for(int i=k;i<n;i++){
        map.put(nums[i-k],map.get(nums[i-k])-1);
        if(map.get(nums[i-k])==0){
            map.remove(nums[i-k]);
        }
        map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        de.addLast(map.lastEntry().getKey());
      }
      while(!de.isEmpty()){
      arr[p++]=de.removeFirst();
      }
        return arr;
    }
}