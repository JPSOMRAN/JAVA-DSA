import java.util.*;

/*
 * QUESTION:
 * Given an R x C grid where 0 = open cell and 1 = wall, find the shortest path length
 * (in steps) from (0, 0) to (R-1, C-1) moving in 4 directions. Return -1 if unreachable.
 *
 * EXPLANATION:
 * 1. Encapsulates coordinates in a clean static class `Cell` overriding `equals()` and `hashCode()`
 *    (demonstrating the Java OOP contract live in interviews).
 * 2. Uses BFS with `ArrayDeque` because every step has equal weight (1), guaranteeing the FIRST
 *    time we reach (R-1, C-1) is the shortest path.
 * 3. CRITICAL BFS BUG: Mark cells `visited` WHEN ENQUEUING (not when dequeuing), otherwise
 *    the same cell gets pushed multiple times -> Memory Limit Exceeded / TLE.
 *
 * TIME COMPLEXITY: O(R * C)
 * SPACE COMPLEXITY: O(R * C)
 *
 * 3 EDGE CASES THAT BREAK NAIVE SOLUTIONS:
 * 1. Start (0,0) or End (R-1,C-1) is blocked (`1`) -> must return -1 immediately.
 * 2. 1x1 open grid `[[0]]` -> must return 0 steps.
 * 3. Unreachable destination completely walled off -> must return -1.
 *
 * OUTPUT:
 * Shortest path steps: 4
 */
public class q5OopAndGridBfs {
    static class Cell {
        final int r, c;
        Cell(int r, int c) { this.r = r; this.c = c; }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Cell other)) return false;
            return r == other.r && c == other.c;
        }

        @Override
        public int hashCode() {
            return Objects.hash(r, c);
        }
    }

    public static void main(String[] args) {
        int[][] grid = {
            {0, 0, 1},
            {1, 0, 0},
            {0, 1, 0}
        };
        System.out.println("Shortest path steps: " + shortestPath(grid));
    }

    public static int shortestPath(int[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        if (grid[0][0] == 1 || grid[rows - 1][cols - 1] == 1) return -1;
        if (rows == 1 && cols == 1) return 0;

        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        Deque<Cell> queue = new ArrayDeque<>();
        Set<Cell> visited = new HashSet<>();

        Cell start = new Cell(0, 0);
        queue.offer(start);
        visited.add(start); // Mark visited ON ENQUEUE

        int steps = 0;
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            steps++;
            for (int i = 0; i < levelSize; i++) {
                Cell curr = queue.poll();
                for (int[] d : dirs) {
                    int nr = curr.r + d[0];
                    int nc = curr.c + d[1];
                    if (nr < 0 || nc < 0 || nr >= rows || nc >= cols || grid[nr][nc] == 1) {
                        continue;
                    }
                    if (nr == rows - 1 && nc == cols - 1) return steps;

                    Cell next = new Cell(nr, nc);
                    if (visited.add(next)) { // Returns true only if not previously visited
                        queue.offer(next);
                    }
                }
            }
        }
        return -1;
    }
}
