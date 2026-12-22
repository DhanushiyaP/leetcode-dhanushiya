// Last updated: 12/22/2026, 2:10:35 PM
1class Solution {
2    public int maxSumSubmatrix(int[][] matrix, int k) {
3        int rows = matrix.length, cols = matrix[0].length;
4        int best = Integer.MIN_VALUE;
5
6        boolean pairRows = rows <= cols;
7        int small = pairRows ? rows : cols;
8        int large = pairRows ? cols : rows;
9
10        for (int start = 0; start < small; start++) {
11            int[] sums = new int[large];
12
13            for (int end = start; end < small; end++) {
14                for (int i = 0; i < large; i++) {
15                    sums[i] += pairRows
16                        ? matrix[end][i]
17                        : matrix[i][end];
18                }
19
20                java.util.TreeSet<Integer> set =
21                    new java.util.TreeSet<>();
22                set.add(0);
23
24                int prefix = 0;
25
26                for (int x : sums) {
27                    prefix += x;
28                    Integer previous = set.ceiling(prefix - k);
29
30                    if (previous != null)
31                        best = Math.max(best, prefix - previous);
32
33                    if (best == k) return k;
34
35                    set.add(prefix);
36                }
37            }
38        }
39
40        return best;
41    }
42}