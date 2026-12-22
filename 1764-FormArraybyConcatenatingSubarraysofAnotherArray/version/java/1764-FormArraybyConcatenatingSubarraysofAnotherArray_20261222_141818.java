// Last updated: 12/22/2026, 2:18:18 PM
1class Solution {
2    public boolean canChoose(int[][] groups, int[] nums) {
3        int i = 0;
4
5        for (int[] group : groups) {
6            boolean found = false;
7
8            while (i + group.length <= nums.length) {
9                int j = 0;
10
11                while (j < group.length && nums[i + j] == group[j])
12                    j++;
13
14                if (j == group.length) {
15                    i += group.length;
16                    found = true;
17                    break;
18                }
19
20                i++;
21            }
22
23            if (!found) return false;
24        }
25
26        return true;
27    }
28}