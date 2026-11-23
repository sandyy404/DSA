package SortingAndSearching;


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Playlist {
   static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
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
      int arr[] = new int[n];
      for (int i = 0; i < n; i++) {
         arr[i] = nextInt();
      }
      int i = 0, len = 0;
      Set<Integer> set = new HashSet<>();
      for (int j = 0; j < n; j++) {
         while (set.contains(arr[j])) {
            set.remove(arr[i]);
            i++;
         }
         set.add(arr[j]);
         len = Math.max(len, j - i + 1);
      }
      System.out.println(len);
   }
}
