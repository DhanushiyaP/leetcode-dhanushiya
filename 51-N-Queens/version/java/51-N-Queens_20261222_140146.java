// Last updated: 12/22/2026, 2:01:46 PM
1
2
3class Solution {
4
5    public List<List<String>> solveNQueens(int n) {
6
7        List<List<String>> result = new ArrayList<>();
8
9        char[][] board = new char[n][n];
10
11        // Create an empty board
12        for (int i = 0; i < n; i++) {
13            for (int j = 0; j < n; j++) {
14                board[i][j] = '.';
15            }
16        }
17
18        // Start from the first row
19        solve(0, board, result);
20
21        return result;
22    }
23
24    private void solve(int row, char[][] board,
25                       List<List<String>> result) {
26
27        // Base case
28        if (row == board.length) {
29
30            List<String> current = new ArrayList<>();
31
32            for (int i = 0; i < board.length; i++) {
33                current.add(new String(board[i]));
34            }
35
36            result.add(current);
37
38            return;
39        }
40
41        // Try every column
42        for (int col = 0; col < board.length; col++) {
43
44            if (isSafe(board, row, col)) {
45
46                // Place queen
47                board[row][col] = 'Q';
48
49                // Explore next row
50                solve(row + 1, board, result);
51
52                // Remove queen
53                board[row][col] = '.';
54            }
55        }
56    }
57
58    private boolean isSafe(char[][] board, int row, int col) {
59
60        int n = board.length;
61
62        // Check upper column
63        for (int i = row - 1; i >= 0; i--) {
64            if (board[i][col] == 'Q') {
65                return false;
66            }
67        }
68
69        // Check upper-left diagonal
70        for (int i = row - 1, j = col - 1;
71             i >= 0 && j >= 0;
72             i--, j--) {
73
74            if (board[i][j] == 'Q') {
75                return false;
76            }
77        }
78
79        // Check upper-right diagonal
80        for (int i = row - 1, j = col + 1;
81             i >= 0 && j < n;
82             i--, j++) {
83
84            if (board[i][j] == 'Q') {
85                return false;
86            }
87        }
88
89        return true;
90    }
91}