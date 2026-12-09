class Solution {
    public int largestRectangleArea(int[] arr) {
        Stack<Integer> st = new Stack<>();
        int max=0;
        int n=arr.length;
        for (int i=0;i<=n;i++) {
            int h=(i==n)?0:arr[i];
            while(!st.isEmpty()&&arr[st.peek()]>h){
                int height=arr[st.pop()];
                int width=st.isEmpty()?i:i-st.peek()-1;
                max=Math.max(max,height*width);
            }
            st.push(i);
        }
        return max; 
    }
}