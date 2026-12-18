// Last updated: 12/18/2026, 12:04:22 PM
1class Solution {
2    public int firstUniqChar(String s) {
3        int[] count = new int[26];
4
5        // First pass: count each letter
6        for (int i = 0; i < s.length(); i++) {
7            char letter = s.charAt(i);
8            count[letter - 'a']++;
9        }
10
11        // Second pass: find the first letter whose count is 1
12        for (int i = 0; i < s.length(); i++) {
13            char letter = s.charAt(i);
14
15            if (count[letter - 'a'] == 1) {
16                return i;
17            }
18        }
19
20        return -1;
21    }
22}