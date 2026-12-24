
import java.util.*;

class Solution {
    public int orangesRotting(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        Queue<int[]> pq = new LinkedList<>();

        int fresh = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 2) {
                    pq.offer(new int[]{i, j});
                }

                if (grid[i][j] == 1) {
                    fresh++;
                }
            }
        }

        if (fresh == 0) return 0;

        int minutes = 0;

        while (!pq.isEmpty()) {

            int x = pq.size();

            for (int y = 0; y < x; y++) {

                int[] current = pq.poll();

                int i = current[0];
                int j = current[1];

                if (i + 1 < m && grid[i + 1][j] == 1) {
                    grid[i + 1][j] = 2;
                    fresh--;
                    pq.offer(new int[]{i + 1, j});
                }

                if (i - 1 >= 0 && grid[i - 1][j] == 1) {
                    grid[i - 1][j] = 2;
                    fresh--;
                    pq.offer(new int[]{i - 1, j});
                }

                if (j + 1 < n && grid[i][j + 1] == 1) {
                    grid[i][j + 1] = 2;
                    fresh--;
                    pq.offer(new int[]{i, j + 1});
                }

                if (j - 1 >= 0 && grid[i][j - 1] == 1) {
                    grid[i][j - 1] = 2;
                    fresh--;
                    pq.offer(new int[]{i, j - 1});
                }
            }

            if (!pq.isEmpty()) {
                minutes++;
            }
        }

        return fresh == 0 ? minutes : -1;
    }
}

