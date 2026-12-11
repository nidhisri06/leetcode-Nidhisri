// Last updated: 11/12/2026, 11:52:37
1class Solution {
2    public void reverseString(char[] s) {
3       int n=s.length;
4       int S =0;
5       int E=n-1;
6       while(S<E){
7        char temp = s[S];
8        s[S]=s[E];
9        s[E]=temp;
10        S++;
11        E--;
12        }
13        for(int i=0;i<n;i++)
14        System.out.print(s[i]+" ");
15    }
16}