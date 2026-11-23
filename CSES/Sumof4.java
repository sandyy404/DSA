

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Sumof4 {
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
      int x = nextInt();
      int arr[] = new int[n];
      for (int i = 0; i < n; i++) {
         arr[i] = nextInt();
      }
      // Arrays.sort(arr);
      boolean found = false;
      int idx1 = -1, idx2 = -1, idx3 = -1, idx4 = -1;
      for (int i = 0; i < n - 3; i++) {
         for (int j = i + 1; j < n - 2; j++) {
            int k = j + 1, l = n - 1;
            while (k < l) {
               if (arr[i] + arr[j] + arr[k] + arr[l] < x) {
                  k++;
               } else if (arr[i] + arr[j] + arr[k] + arr[l] > x) {
                  l--;
               } else {
                  idx1 = i;
                  idx2 = j;
                  idx3 = k;
                  idx4 = l;
                  found = true;
                  break;
               }
            }
            if (found)
               break;
         }
         if (found)
            break;
      }
      if (found) {
         System.out.println((idx1 + 1) + " " + (idx2 + 1) + " " + (idx3 + 1) + " " + (idx4 + 1));
      } else {
         System.out.println("IMPOSSIBLE");
      }
   }
}
