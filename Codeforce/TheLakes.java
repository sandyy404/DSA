import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class TheLakes {
   static BufferedReader br = new BufferedReader(
         new InputStreamReader(System.in));

   static StringTokenizer st;

   static String next() throws IOException {
      while (st == null || !st.hasMoreTokens()) {
         String line = br.readLine();
         if (line == null)
            return null;
         st = new StringTokenizer(line);
      }
      return st.nextToken();
   }

   static int nextInt() throws IOException {
      return Integer.parseInt(next());
   }

   public static void main(String[] args) throws IOException {
      int t = nextInt();
      while (t-- > 0) {
         int n = nextInt(); // no.of rows
         int m = nextInt(); // no.of cols
         int[][] arr = new int[n][m];
         for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
               arr[i][j] = nextInt();
            }
         }
          int max = 0;
         int[] dx = { -1, 1, 0, 0 };
         int[] dy = { 0, 0, -1, 1 };
         for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
               int sum = 0;

               Queue<int[]> q = new LinkedList<>();
               if (arr[i][j] > 0) {
                  sum += arr[i][j];
                  q.add(new int[] { i, j });
                  arr[i][j] = 0;
                  while (!q.isEmpty()) {
                     int[] idx = q.poll();
                     int r = idx[0];
                     int c = idx[1];
                     for (int k = 0; k < 4; k++) {
                        int ni = r + dx[k];
                        int nj = c + dy[k];
                        if (ni >= 0 && ni < n && nj >= 0 && nj < m && arr[ni][nj] > 0) {
                           sum += arr[ni][nj];
                           arr[ni][nj] = 0;
                           q.add(new int[] { ni, nj });
                        }
                     }
                  }
                  max = Math.max(max, sum);
               }
            }
         }
         System.out.println(max);
      }
   }
}
