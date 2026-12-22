// Last updated: 12/22/2026, 2:12:47 PM
1class Solution {
2    public int repeatedStringMatch(String a, String b) {
3        StringBuilder sb = new StringBuilder();
4        int count = 0;
5
6        while (sb.length() < b.length()) {
7            sb.append(a);
8            count++;
9        }
10
11        if (sb.indexOf(b) >= 0) return count;
12
13        sb.append(a);
14        return sb.indexOf(b) >= 0 ? count + 1 : -1;
15    }
16}