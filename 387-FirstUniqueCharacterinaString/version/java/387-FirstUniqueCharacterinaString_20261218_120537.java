// Last updated: 12/18/2026, 12:05:37 PM
1class Solution {
2    public int firstUniqChar(String s) {
3        int[] count = new int[26];
4
5        // Count each lowercase letter
6        for (int i = 0; i < s.length(); i++) {
7            count[s.charAt(i) - 'a']++;
8        }
9
10        // Return the index of the first letter that appears once
11        for (int i = 0; i < s.length(); i++) {
12            if (count[s.charAt(i) - 'a'] == 1) {
13                return i;
14            }
15        }
16
17        return -1;
18    }
19}