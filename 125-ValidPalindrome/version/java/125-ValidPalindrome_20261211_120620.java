// Last updated: 11/12/2026, 12:06:20
1
2class Solution {
3    public boolean isPalindrome(String s) {
4        s=s.toLowerCase().replaceAll("[^a-z0-9]","");
5        int i=0;
6        int j=s.length()-1;
7        while(i<j){
8            if(s.charAt(i)!=s.charAt(j)){
9            return false;
10        }
11        i++;
12        j--;
13    }
14    return true;
15}
16}
17