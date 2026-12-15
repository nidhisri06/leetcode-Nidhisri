// Last updated: 15/12/2026, 09:26:38
1class Solution {
2    public boolean repeatedSubstringPattern(String s) {
3        boolean found=false;
4        for(int i=1;i<=s.length()/2;i++){
5            if(s.length() % i == 0){
6                String sub = s.substring(0,i);
7                if(sub.repeat(s.length()/i).equals(s))
8                return true;
9            }
10        }
11        return false;
12    }
13}