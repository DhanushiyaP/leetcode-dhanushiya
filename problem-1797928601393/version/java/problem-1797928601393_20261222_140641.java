// Last updated: 12/22/2026, 2:06:41 PM
1class Solution {
2    public int findMin(int[] nums) {
3        int left = 0, right = nums.length - 1;
4
5        while (left < right) {
6            int mid = left + (right - left) / 2;
7
8            if (nums[mid] > nums[right])
9                left = mid + 1;
10            else if (nums[mid] < nums[right])
11                right = mid;
12            else
13                right--;
14        }
15
16        return nums[left];
17    }
18}