// Last updated: 12/22/2026, 2:14:40 PM
1class Solution {
2    public int minimumTimeToInitialState(String word, int k) {
3        int n = word.length();
4
5        for (int removed = k, time = 1;
6             removed < n; removed += k, time++) {
7
8            if (word.regionMatches(0, word, removed, n - removed))
9                return time;
10        }
11
12        return (n + k - 1) / k;
13    }
14}