package com.apex.dsa.recursion;

public class JosephusProblem {

    // Recursive function to find the winner
    public static int findPresident(int n, int k) {
        if (n == 1)
            return 1;
        else
            return (findPresident(n - 1, k) + k - 1) % n + 1;
    }

    public static void main(String[] args) {
        int n = 4; // Number of students
        int k = 2; // Song length

        int electedPresident = findPresident(n, k);
        System.out.println("The elected class president is student number: " + electedPresident);
    }
}
