package com.apex.dsa.dp;

public class ClimbingStairs {
    public int climbStairs(int n) {
        if (n <= 2) return n;

        int[] dp = new int[n + 1];
        dp[1] = 1;
        dp[2] = 2;

        for (int i = 3; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }

        return dp[n];
    }

    public int climbStairsMem(int n) {
        if (n <= 2) return n;

        int prev =2;
        int prev2 =1;
        int curr=0;

        for (int i = 3; i <= n; i++) {
            curr=prev+prev2;
            prev2=prev;
            prev=curr;
        }

        return prev;
    }
    public static void main(String[] args) {
        ClimbingStairs solver = new ClimbingStairs();
        int n = 5; // Change this value to test other inputs
        System.out.println("Ways to climb " + n + " stairs: " + solver.climbStairs(n));
        System.out.println("Ways to climb " + n + " stairs: " + solver.climbStairsMem(n));
    }
}

