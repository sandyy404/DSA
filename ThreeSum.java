// import java.io.BufferedReader;
// import java.io.IOException;
// import java.io.InputStreamReader;
// import java.util.HashMap;
// import java.util.StringTokenizer;

// public class Sumof3Value {
//    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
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

//    public static void main(String[] args) throws IOException {
//       int n = nextInt();
//       int x = nextInt();
//       int[] arr = new int[n];
//       for (int i = 0; i < n; i++) {
//          arr[i] = nextInt();
//       }
//       HashMap<Integer, Integer> mp = new HashMap<>();
//       int oneidx = -1;
//       int Secondidx = -1;
//       int tidx = -1;
//       for (int j = 0; j < n; j++) {
//          for (int i = j + 1; i < n; i++) {
//             int sum = arr[i] + arr[j];
//             if (mp.containsKey(x - sum)) {
//                oneidx = mp.get(x - sum) + 1;
//                Secondidx = i + 1;
//                tidx = j + 1;
//                break;
//             }
//             mp.put(arr[i], i);
//          }
//       }
//       if (oneidx != Secondidx) {
//          System.out.print((tidx) + " " + (oneidx) + " " + (Secondidx));
//       } else {
//          System.out.println("IMPOSSIBLE");
//       }
//    }
// }


import java.util.*;
import java.io.*;
 
public class ThreeSum {
    public static void main(String[] args) throws IOException {
        FastScanner sc = new FastScanner();
 
        int n = sc.nextInt();
        long x = sc.nextLong();
 
        int[] arr = new int[n];
        int[] temp = new int[n];
 
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            temp[i] = arr[i];
        }
 
        Arrays.sort(temp);
 
        int i = 0;
        int j = 0;
        int kk = 0;
        boolean found = false;
 
        for(int k = 0; k < n-2; k++) {
            kk = k;
            i = k+1;
            j = n-1;
 
            while(i < j) {
                long sum = (long)temp[k] + temp[i] + temp[j];
 
                if(sum > x) {
                    j--;
                }
                else if(sum < x) {
                    i++;
                }
                else {
                    found = true;
                    break;
                }
            }
 
            if(found) break;
        }
 
        if(!found) {
            System.out.println("IMPOSSIBLE");
            return;
        }
 
        int ans1 = -1;
        int ans2 = -1;
        int ans3 = -1;
 
        for(int idx = 0; idx < n; idx++) {
 
            if(arr[idx] == temp[i] && ans1 == -1) {
                ans1 = idx;
            }
            else if(arr[idx] == temp[j] && ans2 == -1) {
                ans2 = idx;
            }
            else if(arr[idx] == temp[kk] && ans3 == -1) {
                ans3 = idx;
            }
        }
 
        if(ans1 != -1 && ans2 != -1 && ans3 != -1) {
            System.out.println((ans1 + 1) + " " + (ans2 + 1) + " " + (ans3 + 1));
        }
        else {
            System.out.println("IMPOSSIBLE");
        }
    }
 
    static class FastScanner {
        private final InputStream in = System.in;
        private final byte[] buffer = new byte[1 << 16];
        private int ptr = 0, len = 0;
 
        private int read() throws IOException {
            if(ptr >= len) {
                len = in.read(buffer);
                ptr = 0;
                if(len <= 0) return -1;
            }
            return buffer[ptr++];
        }
 
        String next() throws IOException {
            StringBuilder sb = new StringBuilder();
            int c;
 
            while((c = read()) <= ' ') {
                if(c == -1) return null;
            }
 
            do {
                sb.append((char)c);
                c = read();
            } while(c > ' ');
 
            return sb.toString();
        }
 
        int nextInt() throws IOException {
            return Integer.parseInt(next());
        }
 
        long nextLong() throws IOException {
            return Long.parseLong(next());
        }
    }
}