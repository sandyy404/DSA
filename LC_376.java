import java.util.Arrays;

public class LC_376 {
   public static void main(String[] args) {
      int nums[] = { 1, 17, 5, 10, 13, 15, 10, 5, 16, 8 };
      int n = nums.length;
      // int[] dp = new int[n];
      // for (int i = 0; i < n; i++) {
      // Arrays.fill(dp, 1);
      // }
      // int check = 0;
      // for (int i = 1; i < n; i++) {
      // for (int j = i - 1; j >= 0; j--) {
      // int diff = nums[i] - nums[j];
      // if (check == 0) {
      // if (diff > 0) {
      // dp[i] = Math.max(dp[i], 1 + dp[j]);
      // check = +1;
      // } else if (diff < 0) {
      // dp[i] = Math.max(dp[i], 1 + dp[j]);
      // check = -1;
      // } else {
      // check = 0;
      // }
      // } else if (check == -1) {
      // if (diff > 0) {
      // dp[i] = Math.max(dp[i], 1 + dp[j]);
      // check = +1;
      // }
      // } else {
      // if (diff < 0) {
      // dp[i] = Math.max(dp[i], 1 + dp[j]);
      // }
      // }
      // }
      // }
      // int max = 0;
      // for (int val : dp) {
      // max = Math.max(val, max);
      // System.out.print(val + " ");
      // }
      int[] up = new int[n];
      int[] down = new int[n];
      Arrays.fill(up, 1);
      Arrays.fill(down, 1);

      int max = 1;
      for (int i = 1; i < n; i++) {
         for (int j = i - 1; j >= 0; j--) {
            if (nums[i] > nums[j]) {
               // Must come from a sequence that previously went down
               up[i] = Math.max(up[i], 1 + down[j]);
            } else if (nums[i] < nums[j]) {
               // Must come from a sequence that previously went up
               down[i] = Math.max(down[i], 1 + up[j]);
            }
         }
         max = Math.max(max, Math.max(up[i], down[i]));
      }
      for (int val : up) {
         // max = Math.max(val, max);
         System.out.print(val + " ");
      }
      System.out.println();
      for (int val : down) {
         // max = Math.max(val, max);
         System.out.print(val + " ");
      }
      System.out.println();
      System.out.println(max);
   }
}