// Last updated: 11/12/2026, 09:23:15
1class Solution {
2    public int missingNumber(int[] nums) {
3        int sum=0;
4        int n=nums.length;
5        for(int i=0;i<n;i++){
6        sum+=nums[i];
7        }
8         int x=n*(n+1)/2;
9         return x-sum;
10    }
11}      