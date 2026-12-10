// Last updated: 10/12/2026, 10:32:43
1class Solution {
2    public int thirdMax(int[] nums) {
3       int count=0;
4       Arrays.sort(nums);
5       for(int i=nums.length-1;i>=0;i--){
6        if(i==nums.length-1 || nums[i]!= nums[i+1]){
7            count++;
8        }
9        if(count==3)
10        return nums[i];
11       }
12       return nums[nums.length-1];
13    }
14}