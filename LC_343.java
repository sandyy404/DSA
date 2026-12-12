public class LC_343{
   public static int fun(int n, Integer[] dp) {
        if (n == 1)
            return 0;
        int max = 0;
        if (dp[n] != null)
            return dp[n];
        for (int i = 1; i < n; i++) {
            max = Math.max(max, Math.max(i * (n - i), i * fun(n - i,dp)));
        }
        return dp[n] = max;
    }
   public static void main(String[] args) {
      int n = 5;
      Integer dp[] = new Integer[n + 1];
       System.out.println(fun(n, dp));
       for(Integer val:dp){
         System.out.print(val +" ");
       }
   }
}