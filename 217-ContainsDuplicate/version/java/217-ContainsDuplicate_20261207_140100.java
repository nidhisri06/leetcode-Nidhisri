// Last updated: 07/12/2026, 14:01:00
1class Solution {
2    public boolean containsDuplicate(int[] nums) {
3       Arrays.sort(nums);
4        int n=nums.length;
5        for(int i=1;i<n;i++)
6        if(nums[i]==nums[i-1]){
7        return true;
8        }
9        return false;
10        
11    }
12}