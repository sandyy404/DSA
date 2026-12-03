package CSES.DFS;

import java.util.*;
public class PrintDFS {
    public static void dfs(ArrayList<ArrayList<Integer>> adj, boolean[] visited, int source) {
        visited[source] = true; 
        System.out.print(source +" ");
        for (int neighbor : adj.get(source)) {
            if (!visited[neighbor]) {
                dfs(adj, visited, neighbor);
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); 
        int m = sc.nextInt(); 
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) { 
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < m; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt(); 
            adj.get(u).add(v);
            adj.get(v).add(u); 
        }
        boolean[] visited = new boolean[n];
        dfs(adj, visited, 0);
        // int cnt = 0;
        // for (int i = 0; i < n; i++) { 
        //     if (!visited[i]) {
        //         dfs(adj, visited, i);
        //         cnt++;
        //         System.out.println();
        //     }
        // }
        // System.out.println(cnt);
        sc.close();
    }
}
