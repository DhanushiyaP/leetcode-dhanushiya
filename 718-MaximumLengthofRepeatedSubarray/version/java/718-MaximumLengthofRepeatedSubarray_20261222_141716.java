// Last updated: 12/22/2026, 2:17:16 PM
1class Solution {
2    public int findLength(int[] nums1, int[] nums2) {
3        int[] dp = new int[nums2.length + 1];
4        int best = 0;
5
6        for (int i = nums1.length - 1; i >= 0; i--) {
7            for (int j = 0; j < nums2.length; j++) {
8                if (nums1[i] == nums2[j])
9                    dp[j] = dp[j + 1] + 1;
10                else
11                    dp[j] = 0;
12
13                best = Math.max(best, dp[j]);
14            }
15        }
16
17        return best;
18    }
19}