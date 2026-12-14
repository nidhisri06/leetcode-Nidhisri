// Last updated: 14/12/2026, 09:27:01
1class Solution {
2    public int firstUniqChar(String s) {
3        int arr[] = new int[26];
4        for(int i=0;i<s.length();i++){
5            arr[s.charAt(i)-'a']++;
6        }
7        for(int i=0;i<s.length();i++){
8            if((arr[s.charAt(i)-'a'])==1)
9            return i;
10        }
11        return -1;
12
13  }
14}