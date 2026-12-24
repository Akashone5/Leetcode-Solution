class Solution {
    public int bulbSwitch(int n) {
        int count=0;
        for(int i=1;i*i<=n;i++){
            count++;
        }
        return count;
  /*  int arr[]=new int[n];
    Arrays.fill(arr,1);
    for(int i=2;i<=n;i++){
        for(int j=i;j<=n;j+=i){
            if(arr[j-1]==1){
                arr[j-1]=0;
            }
            else arr[j-1]=1;
        }
    }
    int count=0;
    for(int i=0;i<n;i++){
        if(arr[i]==1){
            count++;
        }
    }
    return count;*/
    }
}