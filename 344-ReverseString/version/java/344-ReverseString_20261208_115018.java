// Last updated: 08/12/2026, 11:50:18
1class Solution {
2    public void reverseString(char[] s) {
3        int S=0;
4        int E=s.length-1;
5        while(S<E){
6            char temp = s[S];
7            s[S]= s[E];
8            s[E] = temp;
9            S++;
10            E--;
11        }
12        for(int i=0;i<s.length;i++){
13            System.out.print(s[i]+ " ");
14        }
15    }
16}