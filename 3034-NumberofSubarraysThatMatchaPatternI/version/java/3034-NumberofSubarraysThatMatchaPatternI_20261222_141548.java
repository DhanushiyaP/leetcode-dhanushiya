// Last updated: 12/22/2026, 2:15:48 PM
1class Solution {
2    public int countMatchingSubarrays(int[] nums, int[] pattern) {
3        int count = 0;
4        int m = pattern.length;
5
6        for (int i = 0; i + m < nums.length; i++) {
7            boolean match = true;
8
9            for (int j = 0; j < m; j++) {
10                if (Integer.compare(nums[i + j + 1], nums[i + j])
11                        != pattern[j]) {
12                    match = false;
13                    break;
14                }
15            }
16
17            if (match) count++;
18        }
19
20        return count;
21    }
22}