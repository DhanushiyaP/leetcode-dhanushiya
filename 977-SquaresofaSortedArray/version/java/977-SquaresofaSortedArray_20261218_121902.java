// Last updated: 12/18/2026, 12:19:02 PM
1class Solution {
2    public int[] sortedSquares(int[] nums) {
3        int[] result = new int[nums.length];
4        int left = 0;
5        int right = nums.length - 1;
6        int write = nums.length - 1;
7
8        while (left <= right) {
9            int leftSquare = nums[left] * nums[left];
10            int rightSquare = nums[right] * nums[right];
11
12            if (leftSquare > rightSquare) {
13                result[write] = leftSquare;
14                left++;
15            } else {
16                result[write] = rightSquare;
17                right--;
18            }
19
20            write--;
21        }
22
23        return result;
24    }
25}