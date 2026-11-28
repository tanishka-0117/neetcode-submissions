class Solution {
    public void solve(char[][] board) {

        int m = board.length;
        int n = board[0].length;

        Queue<Integer> q = new LinkedList<>();

        // Step 1: Check first and last column
        for (int i = 0; i < m; i++) {
            if (board[i][0] == 'O') {
                q.offer(i * n);
            }

            if (board[i][n - 1] == 'O') {
                q.offer(i * n + n - 1);
            }
        }

        // Step 2: Check first and last row
        for (int j = 0; j < n; j++) {
            if (board[0][j] == 'O') {
                q.offer(j);
            }

            if (board[m - 1][j] == 'O') {
                q.offer((m - 1) * n + j);
            }
        }

        // Four directions: down, up, right, left
        int[][] directions = {
            {1, 0},
            {-1, 0},
            {0, 1},
            {0, -1}
        };

        // Step 3: BFS from boundary O's
        while (!q.isEmpty()) {

            int curr = q.poll();

            int r = curr / n;
            int c = curr % n;

            if (board[r][c] != 'O') {
                continue;
            }

            // Mark as safe
            board[r][c] = '#';

            for (int[] d : directions) {

                int nr = r + d[0];
                int nc = c + d[1];

                if (nr >= 0 && nr < m &&
                    nc >= 0 && nc < n &&
                    board[nr][nc] == 'O') {

                    q.offer(nr * n + nc);
                }
            }
        }

        // Step 4: Capture surrounded regions
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (board[i][j] == 'O') {
                    board[i][j] = 'X';
                }

                else if (board[i][j] == '#') {
                    board[i][j] = 'O';
                }
            }
        }
    }
}
