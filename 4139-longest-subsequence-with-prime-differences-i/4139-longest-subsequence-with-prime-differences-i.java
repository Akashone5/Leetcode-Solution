class Solution {
    public int longestGoodSubsequence(int[] nums) {
        int n=nums.length;
        return (n%2==0)?n/2:(n/2)+1;
    }
}