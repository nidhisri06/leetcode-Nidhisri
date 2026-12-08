// Last updated: 08/12/2026, 11:55:19
1
2class Solution {
3    public boolean isPalindrome(String s) {
4
5        s = s.toLowerCase().replaceAll("[^a-z0-9]", "");
6
7        int i = 0;
8        int j = s.length() - 1;
9
10        while (i < j) {
11
12            if (s.charAt(i) != s.charAt(j)) {
13                return false;
14            }
15
16            i++;
17            j--;
18        }
19
20        return true;
21    }
22}
23