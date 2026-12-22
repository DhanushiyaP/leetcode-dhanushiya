// Last updated: 12/22/2026, 2:13:50 PM
1class Solution {
2    public boolean hasAllCodes(String s, int k) {
3        if (k > s.length() || k >= 31) return false;
4
5        int total = 1 << k;
6        if (s.length() - k + 1 < total) return false;
7
8        boolean[] seen = new boolean[total];
9        int mask = total - 1, value = 0, count = 0;
10
11        for (int i = 0; i < s.length(); i++) {
12            value = ((value << 1) | (s.charAt(i) - '0')) & mask;
13
14            if (i >= k - 1 && !seen[value]) {
15                seen[value] = true;
16                if (++count == total) return true;
17            }
18        }
19
20        return false;
21    }
22}