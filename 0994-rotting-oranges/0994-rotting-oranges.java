class Solution {
    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        PriorityQueue<int[]> pq = new PriorityQueue<>( (a, b) -> Integer.compare(a[0],b[0]));
        int fresh = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 2) {
                    pq.offer(new int[]{0, i, j});
                } 
                else if (grid[i][j] == 1) {
                    fresh++;
                }
            }
        }
        int[][] directions = {
            {-1, 0}, {1, 0},
            {0, -1}, {0, 1}
        };
        int minutes = 0;
        while (!pq.isEmpty()) {
            int[] current = pq.poll();
            int time = current[0];
            int row = current[1];
            int col = current[2];
            minutes = Math.max(minutes, time);
            for (int[] dir : directions) {
                int nr = row + dir[0];
                int nc = col + dir[1];
                if (nr >= 0 && nr < m &&
                    nc >= 0 && nc < n &&
                    grid[nr][nc] == 1) {
                    grid[nr][nc] = 2;
                    fresh--;
                    pq.offer(new int[]{
                        time + 1, nr, nc
                    });
                }
            }
        }
        return fresh == 0 ? minutes : -1;
    }
}
