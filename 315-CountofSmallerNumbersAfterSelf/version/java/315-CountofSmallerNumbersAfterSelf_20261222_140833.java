// Last updated: 12/22/2026, 2:08:33 PM
1class Solution {
2    private int[] tree;
3
4    private void update(int i) {
5        while (i < tree.length) {
6            tree[i]++;
7            i += i & -i;
8        }
9    }
10
11    private int query(int i) {
12        int sum = 0;
13
14        while (i > 0) {
15            sum += tree[i];
16            i -= i & -i;
17        }
18
19        return sum;
20    }
21
22    public java.util.List<Integer> countSmaller(int[] nums) {
23        int n = nums.length;
24        int[] sorted = nums.clone();
25        java.util.Arrays.sort(sorted);
26
27        tree = new int[n + 1];
28        Integer[] result = new Integer[n];
29
30        for (int i = n - 1; i >= 0; i--) {
31            int rank = java.util.Arrays.binarySearch(sorted, nums[i]) + 1;
32            result[i] = query(rank - 1);
33            update(rank);
34        }
35
36        return java.util.Arrays.asList(result);
37    }
38}