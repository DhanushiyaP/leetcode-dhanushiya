// Last updated: 12/22/2026, 2:08:01 PM
1class Solution {
2    public int[] maxSlidingWindow(int[] nums, int k) {
3        java.util.Deque<Integer> dq = new java.util.ArrayDeque<>();
4        int[] result = new int[nums.length - k + 1];
5
6        for (int i = 0; i < nums.length; i++) {
7            while (!dq.isEmpty() && dq.peekFirst() <= i - k)
8                dq.pollFirst();
9
10            while (!dq.isEmpty() && nums[dq.peekLast()] <= nums[i])
11                dq.pollLast();
12
13            dq.offerLast(i);
14
15            if (i >= k - 1)
16                result[i - k + 1] = nums[dq.peekFirst()];
17        }
18
19        return result;
20    }
21}