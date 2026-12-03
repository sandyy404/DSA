import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Labyrinth {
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

   // static class Node {
   // int r, c;
   // String path;

   // Node(int r, int c, String path) {
   // this.r = r;
   // this.c = c;
   // this.path = path;
   // }
   // }

   // public static int cnt = 0;
   // public static String finalPath = "";

   // public static void bfs(String path, char[][] ch, int i, int j, int[]
   // destination) {
   // int dx[] = { -1, 1, 0, 0 };
   // int dy[] = { 0, 0, -1, 1 };
   // Queue<Node> q = new LinkedList<>();
   // q.add(new Node(i, j, ""));
   // ch[i][j] = '#';
   // while (!q.isEmpty()) {
   // Node idx = q.poll();
   // int r = idx.r;
   // int c = idx.c;
   // if (r == destination[0] && c == destination[1]) {
   // finalPath = idx.path;
   // cnt = finalPath.length();
   // break;
   // }
   // for (int a = 0; a < 4; a++) {
   // int ni = r + dx[a];
   // int nj = c + dy[a];
   // if (ni >= 0 && ni < ch.length && nj >= 0 && nj < ch[0].length && (ch[ni][nj]
   // == '.' || ch[ni][nj] == 'B')) {
   // char move = ' ';
   // if (dx[a] == -1 && dy[a] == 0) {
   // move = 'U';
   // } else if (dx[a] == 1 && dy[a] == 0) {
   // move = 'D';
   // } else if (dx[a] == 0 && dy[a] == -1) {
   // move = 'L';
   // } else if (dx[a] == 0 && dy[a] == 1) {
   // move = 'R';
   // }
   // ch[ni][nj] = '#';
   // q.add(new Node(ni, nj, idx.path + move));
   // }
   // }
   // }
   // }

   // public static void main(String[] args) throws IOException {
   // int h = nextInt();
   // int w = nextInt();
   // char[][] ch = new char[h][w];
   // int destination[] = new int[2];
   // int startX = -1;
   // int startY =-1;
   // for (int i = 0; i < h; i++) {
   // String row = next();
   // for (int j = 0; j < w; j++) {
   // ch[i][j] = row.charAt(j);
   // if (ch[i][j] == 'B') {
   // destination = new int[] { i, j };
   // }
   // if(ch[i][j]=='A'){
   // startX = i;
   // startY = j;
   // }
   // }
   // }
   // String path = "";
   // // for (int i = 0; i < h; i++) {
   // // for (int j = 0; j < w; j++) {
   // // if (ch[i][j] == 'A') {
   // // bfs(path, ch, i, j, destination);
   // // }
   // // }
   // // }
   // bfs(path, ch, startX, startY, destination);
   // if (cnt == 0) {
   // System.out.println("NO");
   // } else {
   // System.out.println("YES");
   // System.out.println(cnt);
   // System.out.println(finalPath);
   // }
   // }

   public static void bfs(char[][] ch, boolean[][] vis, char[][] track, int startX, int startY, int[] destination) {
      int dx[] = { -1, 1, 0, 0 };
      int dy[] = { 0, 0, -1, 1 };
      char dir[] = { 'U', 'D', 'L', 'R' };
      Queue<int[]> q = new LinkedList<>();
      while (!q.isEmpty()) {
         q.add(new int[]{startX,startY});
         int row = 
         vis[startX][startY] = true;
         for(int i=0;i<4;i++){ 
            int r = 
         }
      }
   }

   

   public static void main(String[] args) throws IOException {
      int h = nextInt();
      int w = nextInt();
      char[][] ch = new char[h][w];
      char[][] track = new char[h][w];
      boolean[][] vis = new boolean[h][w];
      int destination[] = new int[2];
      int startX = -1;
      int startY = -1;
      for (int i = 0; i < h; i++) {
         String row = next();
         for (int j = 0; j < w; j++) {
            ch[i][j] = row.charAt(j);
            if (ch[i][j] == 'B') {
               destination = new int[] { i, j };
            }
            if (ch[i][j] == 'A') {
               startX = i;
               startY = j;
            }
         }
      }
      bfs(ch, vis, track, startX, startY, destination);
   }
}
