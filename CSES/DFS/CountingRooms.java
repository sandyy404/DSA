package CSES.DFS;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class CountingRooms {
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

    public static void dfs(char[][] grid, int i, int j) {
        int n = grid.length;
        int m = grid[0].length;
        if (i < 0 || i >= n || j < 0 || j >= m || grid[i][j]=='#')
            return;
         grid[i][j] = '#';
        dfs(grid, i - 1, j);
        dfs(grid, i, j - 1);
        dfs(grid, i + 1, j);
        dfs(grid, i, j + 1);
    }

    public static void main(String[] args) throws IOException {
        int h = nextInt();
        int w = nextInt();
        char[][] map = new char[h][w];
        for (int i = 0; i < h; i++) {
            String row = next();
            for (int j = 0; j < w; j++) {
                map[i][j] = row.charAt(j);
            }
        }
        int rooms = 0;
        for (int i = 0; i < h; i++) {
            for (int j = 0; j < w; j++) {
                if (map[i][j] == '.') {
                    dfs(map, i, j);
                    rooms++;
                }
            }
        }
        System.out.println(rooms);
    }
}

// import java.io.BufferedReader;
// import java.io.IOException;
// import java.io.InputStreamReader;
// import java.util.ArrayDeque;
// import java.util.Queue;
// import java.util.StringTokenizer;

// public class CountingRooms {
// static BufferedReader br = new BufferedReader(new
// InputStreamReader(System.in));
// static StringTokenizer st;

// static String next() throws IOException {
// while (st == null || !st.hasMoreTokens()) {
// String line = br.readLine();
// if (line == null) return null;
// st = new StringTokenizer(line);
// }
// return st.nextToken();
// }

// static int nextInt() throws IOException {
// return Integer.parseInt(next());
// }

// public static void dfs(int startX, int startY, char[][] map) {
// int h = map.length;
// int w = map[0].length;
// int[] dx = {-1, 1, 0, 0};
// int[] dy = {0, 0, -1, 1};
// Queue<int[]>q = new ArrayDeque<>();
// q.add(new int[]{startX, startY});
// map[startX][startY] = '#';
// while (!q.isEmpty()) {
// int[] curr = q.poll();
// int x = curr[0];
// int y = curr[1];
// for (int d = 0; d < 4; d++) {
// int nx = x + dx[d];
// int ny = y + dy[d];
// if (nx >= 0 && nx < h && ny >= 0 && ny < w && map[nx][ny] == '.') {
// map[nx][ny] = '#';
// q.add(new int[]{nx, ny});
// }
// }
// }
// }
// public static void main(String[] args) throws IOException {
// int h = nextInt();
// int w = nextInt();
// char[][] map = new char[h][w];
// for (int i = 0; i < h; i++) {
// String row = next();
// for (int j = 0; j < w; j++) {
// map[i][j] = row.charAt(j);
// }
// }
// int rooms = 0;
// for (int i = 0; i < h; i++) {
// for (int j = 0; j < w; j++) {
// if (map[i][j] == '.') {
// dfs(i, j, map);
// rooms++;
// }
// }
// }

// System.out.println(rooms);
// }
// }
