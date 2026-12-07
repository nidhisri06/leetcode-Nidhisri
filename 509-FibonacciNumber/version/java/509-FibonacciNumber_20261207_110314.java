// Last updated: 07/12/2026, 11:03:14
1class Solution {
2    public int fib(int n) {
3        int n1=0;
4        int n2=1;
5        if(n==0)
6        return 0;
7        if(n==1)
8        return 1;
9        int n3=0;
10        for(int i=1;i<n;i++){
11            n3=n1+n2;
12            n1=n2;
13            n2=n3;
14        }
15        return n3;
16    }
17}