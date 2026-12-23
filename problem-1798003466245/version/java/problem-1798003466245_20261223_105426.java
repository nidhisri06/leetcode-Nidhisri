// Last updated: 23/12/2026, 10:54:26
1class Solution {
2    public int longestPalindrome(String s) {
3
4        int[] arr = new int[128];
5
6        for(int i = 0; i < s.length(); i++) {
7            arr[s.charAt(i)]++;
8        }
9
10        int count = 0;
11
12        for(int i = 0; i < 128; i++) {
13            count = count + (arr[i] / 2) * 2;
14        }
15
16        if(count < s.length()) {
17            count++;
18        }
19
20        return count;
21    }
22}