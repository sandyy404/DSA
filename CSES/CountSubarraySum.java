import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class CountSubarraySum {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;

    static String next() throws IOException {
        while (st == null || !st.hasMoreTokens()) {
            String line = br.readLine();
            if (line == null) return null;
            st = new StringTokenizer(line);
        }
        return st.nextToken();
    }
    static long nextLong() throws IOException {
        return Long.parseLong(next()); 
    }
    public static void main(String[] args) throws IOException {
        int n = (int) nextLong();
        long x = nextLong();
        long[] arr = new long[n];
        for (int i = 0; i < n; i++) {
            arr[i] = nextLong();
        }
        int i = 0;
        long sum = 0;
        int maxLen = 0;
        for (int j = 0; j < n; j++) {
            sum += arr[j];
            while (sum > x && i <= j) {
                sum -= arr[i];
                i++;
            }
            if (sum == x) {
               maxLen++;
            }
        }
        System.out.println(maxLen);
    }
}
