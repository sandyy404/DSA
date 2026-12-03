import java.util.*;

// public class INGRID {
//    public static int[][] distance(ArrayList<ArrayList<Integer>> list, int V, int[]source) {
//       int[][] dist = new int[V + 1][V + 1];
//       for (int i = 0; i <= V; i++) {
//          Arrays.fill(dist, -1);
//       }
//       int dx[] = {1,0};
//       int dy[] = {0,1};
//       Queue<int[]> q = new LinkedList<>();
//       dist[][] = 0;
//       q.add(source);
//       while (!q.isEmpty()) {
//          int u = q.poll();
//          for (int val : list.get(u)) {
//             if (dist[val] == -1) {
//                dist[val] = dist[u] + 1;
//                q.add(val);
//             }
//          }
//       }
//       return dist;
//    }

//    public static void main(String[] args) {
//    int source[] = {2,2};
//    }
// }

public class GridBFS {
    public static int[][] distance(ArrayList<ArrayList<Integer>> grid, int[] source) {
        int rows = grid.size();
        int cols = grid.get(0).size();
        int[][] dist = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            Arrays.fill(dist[i], -1);
        }
        int[] dx = { 1, 0 };
        int[] dy = { 0, 1 };
        Queue<int[]> q = new LinkedList<>();
        dist[source[0]][source[1]] = 0;
        q.add(source);
        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int r = curr[0];
            int c = curr[1];
            for (int i = 0; i < 2; i++) {
                int nr = r + dx[i];
                int nc = c + dy[i];
                if (nr < rows && nc < cols && dist[nr][nc] == -1) {
                    dist[nr][nc] = dist[r][c] + 1;
                    q.add(new int[] { nr, nc });
                }
            }
        }
        return dist;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        ArrayList<ArrayList<Integer>> grid = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            ArrayList<Integer> row = new ArrayList<>();
            for (int j = 0; j < m; j++) {
                row.add(sc.nextInt());
            }
            grid.add(row);
        }
        int source[] = { 2, 2 };
        int[][] dis = distance(grid, source);
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print(dis[i][j] + " ");
            }
            System.out.println();
        }
    }

}
