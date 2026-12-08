// Last updated: 08/12/2026, 21:41:39
1
2class Solution {
3    public int[] twoSum(int[] numbers, int target) {
4        int i=0;
5        int j=numbers.length-1;
6        while(i<j){
7            if(numbers[i]+numbers[j] == target)
8            return new int [] {i+1,j+1};
9            else if(numbers[i]+numbers[j]>target)
10            j--;
11            else 
12            i++;
13        }
14        return new int [] {i+1,j+1};
15    }
16}
17