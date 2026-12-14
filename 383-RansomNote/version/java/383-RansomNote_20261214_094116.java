// Last updated: 14/12/2026, 09:41:16
1class Solution {
2    public boolean canConstruct(String ransomNote, String magazine) {
3		int arr[] = new int[26];
4        for(int i=0;i<magazine.length();i++){
5            arr[magazine.charAt(i)-'a']++;
6        }
7        for(int i=0;i<ransomNote.length();i++){
8            int index=ransomNote.charAt(i)-'a';
9            if(arr[index]==0){
10            return false;
11            }
12            arr[index]--;
13        }
14        return true;
15    }
16}