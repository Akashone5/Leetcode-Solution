class Solution {
    public int sortableIntegers(int[] nums) {
       int n=nums.length;
       int ans=0;
       for(int i=1;i<=n;i++){
        if(n%i!=0) continue;
        boolean t=true;
        int pMax=Integer.MIN_VALUE;
        for(int k=0;k<n;k+=i){
            int min=Integer.MAX_VALUE;
            int max=Integer.MIN_VALUE;
            int count=0;
            for(int j=k;j<k+i;j++){
                min=Math.min(min,nums[j]);
                max=Math.max(max,nums[j]);
            if(j>k&&nums[j-1]>nums[j]) count++;
            }
           if(count>1||(count==1&&nums[k+i-1]>nums[k])||pMax>min){
            t=false;
            break;
           } 
           pMax=max;
        }
           if(t) ans+=i;
        
       } 
       return ans;
    }
}