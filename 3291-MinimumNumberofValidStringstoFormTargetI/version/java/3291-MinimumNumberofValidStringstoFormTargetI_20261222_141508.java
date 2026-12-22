// Last updated: 12/22/2026, 2:15:08 PM
1class Solution {
2    static class Trie {
3        Trie[] next = new Trie[26];
4    }
5
6    public int minValidStrings(String[] words, String target) {
7        Trie root = new Trie();
8
9        for (String word : words) {
10            Trie node = root;
11            for (char c : word.toCharArray()) {
12                int i = c - 'a';
13                if (node.next[i] == null) node.next[i] = new Trie();
14                node = node.next[i];
15            }
16        }
17
18        int n = target.length();
19        int[] dp = new int[n + 1];
20        java.util.Arrays.fill(dp, n + 1);
21        dp[0] = 0;
22
23        for (int i = 0; i < n; i++) {
24            if (dp[i] > n) continue;
25
26            Trie node = root;
27            for (int j = i; j < n; j++) {
28                node = node.next[target.charAt(j) - 'a'];
29                if (node == null) break;
30                dp[j + 1] = Math.min(dp[j + 1], dp[i] + 1);
31            }
32        }
33
34        return dp[n] > n ? -1 : dp[n];
35    }
36}