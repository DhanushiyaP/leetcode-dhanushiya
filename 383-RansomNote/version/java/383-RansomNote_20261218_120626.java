// Last updated: 12/18/2026, 12:06:26 PM
1class Solution {
2    public boolean canConstruct(String ransomNote, String magazine) {
3        int[] count = new int[26];
4
5        // Count the letters available in magazine
6        for (int i = 0; i < magazine.length(); i++) {
7            count[magazine.charAt(i) - 'a']++;
8        }
9
10        // Use one available letter for each ransomNote character
11        for (int i = 0; i < ransomNote.length(); i++) {
12            int index = ransomNote.charAt(i) - 'a';
13
14            if (count[index] == 0) {
15                return false;
16            }
17
18            count[index]--;
19        }
20
21        return true;
22    }
23}