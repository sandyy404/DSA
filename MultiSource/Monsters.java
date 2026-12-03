
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Monsters {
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

   static class Node {
      int r, c;
      String path;

      Node(int r, int c, String path) {
         this.r = r;
         this.c = c;
         this.path = path;
      }
   }

   public static int cnt = 0;
   public static String finalPath = "";

   public static void bfs(char[][] ch, int i, int j, String path) {
      Queue<Node> q = new LinkedList<>();
      int[] dx = { -1, 1, 0, 0 };
      int dy[] = { 0, 0, -1, 1 };
      char[] dir = { 'U', 'D', 'L', 'R' };
      q.add(new Node(i, j, ""));
      while (!q.isEmpty()) {
         Node idx = q.poll();
         int r = idx.r;
         int c = idx.c;
         if (r == 0 || r == ch.length - 1 || c == 0 || c == ch[0].length-1) {
            finalPath = idx.path;
            cnt = finalPath.length();
            break;
         }
         for (int s = 0; s < 4; s++) {
            int ni = r + dx[s];
            int nj = c + dy[s];
            if (ni >= 0 && ni < ch.length && nj >= 0 && nj < ch[0].length && ch[ni][nj] == '.') {
               ch[ni][nj] = '#';
               q.add(new Node(ni, nj, idx.path + dir[s]));
            }
         }
      }
   }
   public static void main(String[] args) throws IOException {
      int h = nextInt();
      int w = nextInt();
      char[][] ch = new char[h][w];
      int startX = -1;
      int startY = -1;
      for (int i = 0; i < h; i++) {
         String s = next();
         for (int j = 0; j < w; j++) {
            ch[i][j] = s.charAt(j);
            if (ch[i][j] == 'A') {
               startX = i;
               startY = j;
            }
         }
      }
      String path = "";
      bfs(ch, startX, startY, path);
      if (cnt == 0) {
         System.out.println("NO");
      } else {
         System.out.println("YES");
         System.out.println(cnt);
         System.out.println(finalPath);
      }
   }
}