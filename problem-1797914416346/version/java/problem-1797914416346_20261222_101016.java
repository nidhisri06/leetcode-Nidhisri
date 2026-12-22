// Last updated: 22/12/2026, 10:10:16
1class Solution {
2    public boolean isPalindrome(int x) {
3        if(x < 0 || (x % 10 == 0 && x != 0)){
4            return false;
5        }
6        int rev=0;
7        while(x>rev){
8            int temp=x%10;
9            rev=rev*10+temp;
10             x=x/10;  
11        }
12        if(x==rev||x==rev/10){
13         return true;
14        }
15        return false;
16    }
17}