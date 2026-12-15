// Last updated: 15/12/2026, 10:05:13
1class Solution {
2    public int numOfStrings(String[] patterns, String word) {
3        int count=0;
4        for(int i=0;i<patterns.length;i++){
5            if(word.contains(patterns[i])){
6                count++;
7            }
8        }
9        return count;
10        
11    }
12}