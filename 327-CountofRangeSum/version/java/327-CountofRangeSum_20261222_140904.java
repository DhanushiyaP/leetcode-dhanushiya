// Last updated: 12/22/2026, 2:09:04 PM
1class Solution {
2    public int countRangeSum(int[] nums, int lower, int upper) {
3        long[] prefix = new long[nums.length + 1];
4
5        for (int i = 0; i < nums.length; i++)
6            prefix[i + 1] = prefix[i] + nums[i];
7
8        return (int) sort(prefix, new long[prefix.length],
9                          0, prefix.length, lower, upper);
10    }
11
12    private long sort(long[] a, long[] temp, int left, int right,
13                      int lower, int upper) {
14        if (right - left <= 1) return 0;
15
16        int mid = left + (right - left) / 2;
17        long count = sort(a, temp, left, mid, lower, upper)
18                   + sort(a, temp, mid, right, lower, upper);
19
20        int lo = mid, hi = mid;
21
22        for (int i = left; i < mid; i++) {
23            while (lo < right && a[lo] - a[i] < lower) lo++;
24            while (hi < right && a[hi] - a[i] <= upper) hi++;
25            count += hi - lo;
26        }
27
28        int i = left, j = mid, p = left;
29
30        while (i < mid && j < right)
31            temp[p++] = a[i] <= a[j] ? a[i++] : a[j++];
32
33        while (i < mid) temp[p++] = a[i++];
34        while (j < right) temp[p++] = a[j++];
35
36        System.arraycopy(temp, left, a, left, right - left);
37        return count;
38    }
39}