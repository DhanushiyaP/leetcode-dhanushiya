// Last updated: 12/22/2026, 2:16:23 PM
1class Solution {
2    public java.util.List<Integer> beautifulIndices(
3            String s, String a, String b, int k) {
4
5        java.util.List<Integer> result = new java.util.ArrayList<>();
6        java.util.List<Integer> positions = new java.util.ArrayList<>();
7
8        int pos = s.indexOf(b);
9        while (pos != -1) {
10            positions.add(pos);
11            pos = s.indexOf(b, pos + 1);
12        }
13
14        int j = 0;
15        int i = s.indexOf(a);
16
17        while (i != -1) {
18            while (j < positions.size() && positions.get(j) < i - k)
19                j++;
20
21            if (j < positions.size() && positions.get(j) <= i + k)
22                result.add(i);
23
24            i = s.indexOf(a, i + 1);
25        }
26
27        return result;
28    }
29}