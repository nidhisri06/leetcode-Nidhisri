// Last updated: 09/12/2026, 09:46:36
1class Solution {
2    public List<List<Integer>> threeSum(int[] nums) {
3        List<List<Integer>> ans = new ArrayList<>();
4        Arrays.sort(nums);
5        for(int i=0;i<nums.length-2;i++){
6            if(i>0 && nums[i]==nums[i-1])
7            continue;
8            int j=i+1;
9            int k=nums.length-1;
10            while(j<k){
11                int sum = nums[i]+nums[j]+nums[k];
12                if(sum==0){
13                ans.add(Arrays.asList(nums[i],nums[j],nums[k]));
14                j++;
15                k--;
16                while(j<k && nums[j]==nums[j-1])
17                j++;
18                while(j<k && nums[k]==nums[k+1])
19                k--;
20                }
21                else if(sum<0){
22                j++;
23                }
24                else{
25                k--;
26                }
27            }
28
29        }
30            return ans;
31    }
32}