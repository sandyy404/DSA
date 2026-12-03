
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Sumof4 {

    static BufferedReader br = new BufferedReader(
        new InputStreamReader(System.in)
    );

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
        long x = Long.parseLong(next());
        int[][] arr = new int[n][2];
        for (int i = 0; i < n; i++) {
            arr[i][0] = nextInt();
            arr[i][1] = i + 1;
        }
        Arrays.sort(arr, (a, b) -> Integer.compare(a[0], b[0]));
        for (int i = 0; i < n - 3; i++) {
            for (int j = i + 1; j < n - 2; j++) {
                int k = j + 1;
                int l = n - 1;
                while (k < l) {
                    long sum = (long) arr[i][0] + arr[j][0] + arr[k][0] + arr[l][0];
                    if (sum < x) {
                        k++;
                    }
                    else if (sum > x) {
                        l--;
                    }
                    else {
                        System.out.println(arr[i][1] + " " +arr[j][1] + " " + arr[k][1] + " " + arr[l][1]);
                        return;
                    }
                }
            }
        }

        System.out.println("IMPOSSIBLE");
    }
}
