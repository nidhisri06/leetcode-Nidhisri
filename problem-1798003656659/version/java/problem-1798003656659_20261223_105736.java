// Last updated: 23/12/2026, 10:57:36
1class Solution {
2    public int longestPalindrome(String s) {
3        int[] arr = new int[128];
4        for(int i = 0; i < s.length(); i++) {
5            arr[s.charAt(i)]++;
6        }
7        int count = 0;
8        for(int i = 0; i < 128; i++) {
9            count = count + (arr[i] / 2) * 2;
10        }
11        if(count < s.length()) {
12            count++;
13        }
14        return count;
15    }
16}