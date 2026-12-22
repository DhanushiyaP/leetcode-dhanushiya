// Last updated: 12/22/2026, 2:07:10 PM
1class Solution {
2    public int maximumGap(int[] nums) {
3        int n = nums.length;
4        if (n < 2) return 0;
5
6        int min = nums[0], max = nums[0];
7
8        for (int x : nums) {
9            min = Math.min(min, x);
10            max = Math.max(max, x);
11        }
12
13        if (min == max) return 0;
14
15        int size = Math.max(1, (max - min + n - 2) / (n - 1));
16        int count = (max - min) / size + 1;
17
18        int[] low = new int[count];
19        int[] high = new int[count];
20
21        java.util.Arrays.fill(low, Integer.MAX_VALUE);
22        java.util.Arrays.fill(high, Integer.MIN_VALUE);
23
24        for (int x : nums) {
25            int i = (x - min) / size;
26            low[i] = Math.min(low[i], x);
27            high[i] = Math.max(high[i], x);
28        }
29
30        int previous = min, gap = 0;
31
32        for (int i = 0; i < count; i++) {
33            if (low[i] == Integer.MAX_VALUE) continue;
34            gap = Math.max(gap, low[i] - previous);
35            previous = high[i];
36        }
37
38        return gap;
39    }
40}