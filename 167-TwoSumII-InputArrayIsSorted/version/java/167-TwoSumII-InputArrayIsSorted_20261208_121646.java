// Last updated: 08/12/2026, 12:16:46
1
2class Solution {
3    public int[] twoSum(int[] numbers, int target) {
4
5        int i = 0;
6        int j = numbers.length - 1;
7
8        while (i < j) {
9
10            int sum = numbers[i] + numbers[j];
11
12            if (sum == target) {
13                return new int[]{i + 1, j + 1};
14            }
15            else if (sum < target) {
16                i++;
17            }
18            else {
19                j--;
20            }
21        }
22
23        return new int[]{-1, -1};
24    }
25}
26