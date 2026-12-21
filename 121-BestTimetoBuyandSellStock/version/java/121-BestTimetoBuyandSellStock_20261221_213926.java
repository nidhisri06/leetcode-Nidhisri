// Last updated: 21/12/2026, 21:39:26
1class Solution {
2    public int maxProfit(int[] prices) {
3       int min=prices[0];
4       int profit=0;
5       for(int i=0;i<prices.length;i++){
6        if(prices[i]<min){
7            min=prices[i];
8        }
9        int diff = prices[i]-min;
10        if(diff>profit){
11            profit=diff;
12        }  
13             }
14             return profit;
15    }
16}