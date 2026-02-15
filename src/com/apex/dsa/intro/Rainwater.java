package com.apex.dsa.intro;

import java.util.Arrays;

public class Rainwater {
    static int trap(int[] height) {
        int result=0;
        int[] leftMax = new int[height.length];
        int[] rightMax = new int[height.length];
        leftMax[0] = height[0];
        rightMax[height.length-1] = height[height.length-1];
        // leftMax
        for(int i=1; i< height.length; i++){
            leftMax[i] = Math.max(leftMax[i-1], height[i]);
        }
        System.out.println(Arrays.toString(leftMax));
        // RightMax
        for(int i=height.length-2; i>= 0; i--){
            rightMax[i] = Math.max(rightMax[i+1], height[i]);
        }
        System.out.println(Arrays.toString(rightMax));

        // Water
        for(int i=1; i< height.length-1; i++){
            int wallHeight = Math.min(leftMax[i-1], rightMax[i+1]);
            if(wallHeight > height[i]) result += wallHeight - height[i];
        }

        return result;
    }

    static int trapOpt(int[] height) {
        int left=0, leftMax=0, rightMax=0, water=0;
        int right  = height.length-1;
        while(left < right){
            if(height[left]< height[right]){
                    if(leftMax > height[left]){
                        water += leftMax-height[left];
                    }else{
                        leftMax = height[left];
                    }
                    left++;

            }else{
                if(rightMax > height[right] ){
                    water += rightMax - height[right];
                }else{
                    rightMax = height[right];
                }
                right--;
            }
        }
        return water;

    }

    public static void main(String[] args) {
        System.out.println(trap(new int[]{0,1,0,2,1,0,1,3,2,1,2,1}));
        System.out.println(trapOpt(new int[]{0,1,0,2,1,0,1,3,2,1,2,1}));

    }
}
