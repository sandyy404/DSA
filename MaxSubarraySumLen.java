import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class MaxSubarraySumLen {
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
   public static void main(String[] args)  throws IOException{
    int n = nextInt();
    int arr[] = new int[n];
    long sum =0;
    long msum =0;
    int i=0,j=0;
    while(j<n){
        sum +=arr[j];
        if(j-i+1>)
    }
   }
}


