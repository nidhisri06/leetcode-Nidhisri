// Last updated: 11/12/2026, 11:40:27
1class Solution {
2    public int[] runningSum(int[] nums) {
3        int n=nums.length;
4        int sum=0;
5        for(int i=0;i<n;i++){
6            sum=sum+nums[i];
7            nums[i]=sum;
8        }
9        return nums;
10    }
11}