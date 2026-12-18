// Last updated: 12/18/2026, 12:17:14 PM
1class Solution {
2    public int removeElement(int[] nums, int val) {
3        int nextPosition = 0;
4
5        for (int i = 0; i < nums.length; i++) {
6            if (nums[i] != val) {
7                nums[nextPosition] = nums[i];
8                nextPosition++;
9            }
10        }
11
12        return nextPosition;
13    }
14}