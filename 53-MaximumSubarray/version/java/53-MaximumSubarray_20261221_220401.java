// Last updated: 21/12/2026, 22:04:01
1class Solution {
2    public int maxSubArray(int[] nums) {
3
4        int sum = 0;
5        int max = nums[0];
6
7        for(int i = 0; i < nums.length; i++) {
8
9            sum = sum + nums[i];
10
11            if(sum > max) {
12                max = sum;
13            }
14
15            if(sum < 0) {
16                sum = 0;
17            }
18        }
19
20        return max;
21    }
22}