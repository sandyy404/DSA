package BFS;

// import java.util.*;

// public class Imp {

//    public static ArrayList<ArrayList<Integer>> createGraph(int V, int[][] edges) {
//       ArrayList<ArrayList<Integer>> list = new ArrayList<>();
//       for (int i = 0; i < V; i++) {
//          list.add(new ArrayList<>());
//       }
//       for (int[] e : edges) {
//          int u = e[0];
//          int v = e[1];
//          list.get(u).add(v);
//          list.get(v).add(u);
//       }
//       return list;
//    }

//    public static ArrayList<Integer> traverseBFS(ArrayList<ArrayList<Integer>> list, int V, int source) {
//       boolean vis[] = new boolean[V + 1];
//       ArrayList<Integer> nodes = new ArrayList<>();
//       Queue<Integer> q = new LinkedList<>();
//       vis[source] = true;
//       q.add(source);
//       while (!q.isEmpty()) {
//          int u = q.poll();
//          nodes.add(u);
//          for (int val : list.get(u)) {
//             if (!vis[val]) {
//                vis[val] = true;
//                q.add(val);
//             }
//          }
//       }
//       return nodes;
//    }

//    public static ArrayList<Integer> distance(ArrayList<ArrayList<Integer>> list, int V, int source) {
//       int vis[] = new int[V + 1];
//       for (int i = 0; i <= V; i++) {
//          vis[i] = -1;
//       }
//       ArrayList<Integer> nodes = new ArrayList<>();
//       Queue<Integer> q = new LinkedList<>();
//       vis[source] = 0;
//       q.add(source);
//       while (!q.isEmpty()) {
//          int u = q.poll();
//          nodes.add(u);
//          for (int val : list.get(u)) {
//             if (vis[val] == -1) {
//                vis[val] = vis[u] + 1;
//                q.add(val);
//             }
//          }
//       }
//       return nodes;
//    }

//    public static void main(String[] args) {
//       int v = 6;
//       int source = 1;
//       int edges[][] = {
//             { 1, 2 },
//             { 1, 3 },
//             { 1, 4 },
//             { 2, 6 },
//             { 4, 5 },
//             { 5, 6 }
//       };

//       ArrayList<ArrayList<Integer>> create = createGraph(v, edges);
//       ArrayList<Integer> traverse = traverseBFS(create, v, source);
//       ArrayList<Integer> dis = distance(create, v, source);

//       for (int val : traverse) {
//          System.out.print(val + " ");
//       }
//       for (int val : dis) {
//          System.out.print(val + " ");
//       }
//    }
// }

import java.util.*;

public class Imp {

   public static ArrayList<ArrayList<Integer>> createGraph(int V, int[][] edges) {
      ArrayList<ArrayList<Integer>> list = new ArrayList<>();
      for (int i = 0; i <= V; i++) {
         list.add(new ArrayList<>());
      }
      for (int[] e : edges) {
         int u = e[0];
         int v = e[1];
         list.get(u).add(v);
         list.get(v).add(u);
      }
      return list;
   }

   public static ArrayList<Integer> traverseBFS(ArrayList<ArrayList<Integer>> list, int V, int source) {
      boolean[] vis = new boolean[V + 1];
      ArrayList<Integer> nodes = new ArrayList<>();
      Queue<Integer> q = new LinkedList<>();

      vis[source] = true;
      q.add(source);

      while (!q.isEmpty()) {
         int u = q.poll();
         nodes.add(u);
         for (int val : list.get(u)) {
            if (!vis[val]) {
               vis[val] = true;
               q.add(val);
            }
         }
      }
      return nodes;
   } 

   public static int[] distance(ArrayList<ArrayList<Integer>> list, int V, int source) {
      int[] dist = new int[V + 1];
      Arrays.fill(dist, -1);
      Queue<Integer> q = new LinkedList<>();

      dist[source] = 0;
      q.add(source);

      while (!q.isEmpty()) {
         int u = q.poll();
         for (int val : list.get(u)) {
            if (dist[val] == -1) {
               dist[val] = dist[u] + 1;
               q.add(val);
            }
         }
      }
      return dist;
   }

   public static ArrayList<Integer> LevelOrder(ArrayList<ArrayList<Integer>> list, int V, int source) {
      boolean[] vis = new boolean[V + 1];
      ArrayList<Integer> nodes = new ArrayList<>();
      Queue<Integer> q = new LinkedList<>();

      vis[source] = true;
      q.add(source);

      while (!q.isEmpty()) {
         int u = q.poll();
         int size = list.get(u).size();
         while (size-- > 0) {
            nodes.add(u);
            for (int val : list.get(u)) {
               if (!vis[val]) {
                  vis[val] = true;
                  q.add(val);
               }
            }
            System.out.println();
         }
      }
      return nodes;
   }

   public static void main(String[] args) {
      int v = 6;
      int source = 1;
      int[][] edges = { { 1, 2 }, { 1, 3 }, { 1, 4 }, { 2, 6 }, { 4, 5 }, { 5, 6 } };

      ArrayList<ArrayList<Integer>> graph = createGraph(v, edges);
      ArrayList<Integer> traverse = traverseBFS(graph, v, source);
      ArrayList<Integer> lOrder = LevelOrder(graph, v, source);
      int[] dist = distance(graph, v, source);
      System.out.print("BFS Traversal: ");
      for (int val : traverse) {
         System.out.print(val + " ");
      }
      System.out.print("\nShortest Distances from " + source + ": ");
      for (int i = 1; i <= v; i++) {
         System.out.print(i + "->" + dist[i] + " ");
      }
      System.out.print("\nLevelOrder Traversal \n");
      for(int val:lOrder){
         System.out.print(val +" ");
      }
   }
}
