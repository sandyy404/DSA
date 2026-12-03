// import java.io.BufferedReader;
// import java.io.IOException;
// import java.io.InputStreamReader;
// import java.util.StringTokenizer;

// public class MassageRoute {
//    static BufferedReader br = new BufferedReader(
//          new InputStreamReader(System.in));

//    static StringTokenizer st;

//    static String next() throws IOException {
//       while (st == null || !st.hasMoreTokens()) {
//          String line = br.readLine();
//          if (line == null)
//             return null;
//          st = new StringTokenizer(line);
//       }
//       return st.nextToken();
//    }

//    static int nextInt() throws IOException {
//       return Integer.parseInt(next());
//    }

//    public static int[] route(int n, int m, int source, int[][] connections) {
//       int vertices[] = new int[m];
//       return null;
//    }

//    public static void main(String[] args) throws IOException {
//       int n = nextInt();
//       int m = nextInt();
//       int source = 1;
//       int destionation = n;
//       int connections[][] = new int[m][2];
//       for (int i = 0; i < m; i++) {
//          for (int j = 0; j < 2; j++) {
//             connections[i][j] = nextInt();
//          }
//       }
//       int[] vertices = route(n, m, source, connections);
//    }
// }


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;
import java.util.StringTokenizer;

public class MassageRoute {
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

   public static int[] route(int n, int m, int source, int[][] connections) {
      int destination = n;

      // Build fast flat adjacency list using primitive arrays
      int[] head = new int[n + 1];
      Arrays.fill(head, -1);
      int[] to = new int[2 * m];
      int[] nextEdge = new int[2 * m];
      int edgeIdx = 0;

      for (int i = 0; i < m; i++) {
         int a = connections[i][0];
         int b = connections[i][1];

         to[edgeIdx] = b;
         nextEdge[edgeIdx] = head[a];
         head[a] = edgeIdx++;

         to[edgeIdx] = a;
         nextEdge[edgeIdx] = head[b];
         head[b] = edgeIdx++;
      }

      // BFS to find the shortest path
      int[] parent = new int[n + 1];
      Arrays.fill(parent, -1);
      int[] dist = new int[n + 1];

      Queue<Integer> queue = new ArrayDeque<>();
      parent[source] = 0; // Marks source as visited with no parent
      dist[source] = 1;   // Count of computers on the route
      queue.add(source);

      while (!queue.isEmpty()) {
         int u = queue.poll();
         if (u == destination) {
            break;
         }

         for (int e = head[u]; e != -1; e = nextEdge[e]) {
            int v = to[e];
            if (parent[v] == -1) {
               parent[v] = u;
               dist[v] = dist[u] + 1;
               queue.add(v);
            }
         }
      }

      // Destination unreachable
      if (parent[destination] == -1) {
         return null;
      }

      // Reconstruct the path in reverse order
      int k = dist[destination];
      int[] vertices = new int[k];
      int curr = destination;
      for (int i = k - 1; i >= 0; i--) {
         vertices[i] = curr;
         curr = parent[curr];
      }

      return vertices;
   }

   public static void main(String[] args) throws IOException {
      int n = nextInt();
      int m = nextInt();
      int source = 1;
      int[][] connections = new int[m][2];
      for (int i = 0; i < m; i++) {
         for (int j = 0; j < 2; j++) {
            connections[i][j] = nextInt();
         }
      }

      int[] vertices = route(n, m, source, connections);

      if (vertices == null) {
         System.out.println("IMPOSSIBLE");
      } else {
         StringBuilder sb = new StringBuilder();
         sb.append(vertices.length).append('\n');
         for (int i = 0; i < vertices.length; i++) {
            sb.append(vertices[i]);
            if (i + 1 < vertices.length) {
               sb.append(' ');
            }
         }
         System.out.println(sb);
      }
   }
}
