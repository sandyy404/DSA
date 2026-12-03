package MultiSource;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class p_1 {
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
      int n = nextInt();
      int m = nextInt();
      char ch[][] = new char[n][m];
      for (int i = 0; i < n; i++) {
         String row = next();
         for (int j = 0; j < m; j++) {
            ch[i][j] = row.charAt(j);
         }
      }
      int dis[][] = new int[n][m];
      for (int i = 0; i < n; i++) {
         Arrays.fill(dis[i], -1);
      }
      Queue<int[]> q = new LinkedList<>();
      for (int i = 0; i < n; i++) {
         for (int j = 0; j < m; j++) {
            if (ch[i][j] == '.') {
               q.add(new int[] { i, j });
               dis[i][j] = 0;
            }
         }
      }
      int dx[] = { -1, 1, 0, 0 };
      int dy[] = { 0, 0, -1, 1 };
      while (!q.isEmpty()) {
         int[] idx = q.poll();
         int r = idx[0];
         int c = idx[1];
         for (int i = 0; i < 4; i++) {
            int nx = r + dx[i];
            int ny = c + dy[i];
            if (nx >= 0 && nx < n && ny >= 0 && ny < m && dis[nx][ny] == -1) {       //&& ch[nx][ny] == '#'
               dis[nx][ny] = 1 + dis[r][c];
               ch[nx][ny] = '.';
               q.add(new int[] { nx, ny });
            }
         }
      }
      for (int i = 0; i < n; i++) {
         for (int j = 0; j < m; j++) {
            System.out.print(dis[i][j] + " ");
         }
         System.out.println();
      }
   }
}
