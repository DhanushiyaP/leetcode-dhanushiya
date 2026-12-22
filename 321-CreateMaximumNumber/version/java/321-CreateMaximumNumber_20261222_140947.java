// Last updated: 12/22/2026, 2:09:47 PM
1class Solution {
2    public int[] maxNumber(int[] nums1, int[] nums2, int k) {
3        int[] best = new int[k];
4
5        for (int i = Math.max(0, k - nums2.length);
6             i <= Math.min(k, nums1.length); i++) {
7
8            int[] a = pick(nums1, i);
9            int[] b = pick(nums2, k - i);
10            int[] merged = merge(a, b);
11
12            if (greater(merged, 0, best, 0))
13                best = merged;
14        }
15
16        return best;
17    }
18
19    private int[] pick(int[] nums, int k) {
20        int[] result = new int[k];
21        int top = 0, drop = nums.length - k;
22
23        for (int x : nums) {
24            while (top > 0 && drop > 0 && result[top - 1] < x) {
25                top--;
26                drop--;
27            }
28
29            if (top < k) result[top++] = x;
30            else drop--;
31        }
32
33        return result;
34    }
35
36    private boolean greater(int[] a, int i, int[] b, int j) {
37        while (i < a.length && j < b.length && a[i] == b[j]) {
38            i++;
39            j++;
40        }
41
42        return j == b.length ||
43               (i < a.length && a[i] > b[j]);
44    }
45
46    private int[] merge(int[] a, int[] b) {
47        int[] result = new int[a.length + b.length];
48        int i = 0, j = 0;
49
50        for (int p = 0; p < result.length; p++) {
51            if (greater(a, i, b, j))
52                result[p] = a[i++];
53            else
54                result[p] = b[j++];
55        }
56
57        return result;
58    }
59}