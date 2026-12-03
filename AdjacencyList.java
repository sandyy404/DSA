import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class AdjacencyList {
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

   public static ArrayList<ArrayList<Integer>> createList(int cities, int rodes, ArrayList<ArrayList<Integer>> list) {
      ArrayList<ArrayList<Integer>> mat = new ArrayList<>();
      for (int i = 0; i <= cities; i++) {
         mat.add(new ArrayList<>());
      }
      for (int i = 0; i < rodes; i++) {
         int city1 = list.get(i).get(0);
         int city2 = list.get(i).get(1);
         mat.get(city1).add(city2);
         mat.get(city2).add(city1);
      }
      return mat;
   }

   public static void main(String[] args) throws IOException {
      int cities = nextInt();
      int rodes = nextInt();
      ArrayList<ArrayList<Integer>> list = new ArrayList<>();
      for (int i = 0; i < rodes; i++) {
         ArrayList<Integer> arr = new ArrayList<>();
         arr.add(nextInt());
         arr.add(nextInt());
         list.add(arr);
      }
      ArrayList<ArrayList<Integer>> arr = createList(cities, rodes, list);
      for (int i = 1; i <= cities; i++) {
         System.out.print(arr.get(i).size() + " ");
         Collections.sort(arr.get(i));
         for (int j = 0; j < arr.get(i).size(); j++) {
            System.out.print(arr.get(i).get(j) + " ");
         }
         System.out.println();
      }
   }
}
