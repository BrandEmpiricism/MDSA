package com.apex.dsa.dp;

//https://leetcode.com/problems/house-robber/description/
public class HouseRobber2 {
    public int rob(int[] nums) {
        int n = nums.length;
        if (n == 0) return 0;
        if (n == 1) return nums[0];

        int[] dp = new int[n];
        dp[0] = nums[0];
        dp[1] = Math.max(nums[0], nums[1]);

        for (int i = 2; i < n; i++) {
            dp[i] = Math.max(dp[i - 1], dp[i - 2] + nums[i]);
        }

        return dp[n - 1];
    }

    public int robMem(int[] nums) {
        int n = nums.length;
        if (n == 0) return 0;
        if (n == 1) return nums[0];


        int prev1= nums[0];
        int prev = Math.max(nums[0], nums[1]);
        int curr=0;

        for (int i = 2; i < n; i++) {

            curr = Math.max(prev, prev1 + nums[i]);
            prev1=prev;
            prev=curr;
        }

        return prev;
    }

    static int robMem2(int[] nums){
        int prev1= nums[0];
        int prev = Math.max(nums[0], nums[1]);
        int curr=0;

        return prev;

    }

    public static void main(String[] args) {
        HouseRobber2 solver = new HouseRobber2();
        int[] houses = {2, 7, 9, 3, 1}; // Example input

        System.out.println("Maximum amount that can be robbed: " + solver.rob(houses));
        System.out.println("Maximum amount that can be robbedM: " + solver.robMem(houses));
    }
}
