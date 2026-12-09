// https://www.geeksforgeeks.org/problems/matrix-chain-multiplication0303/1

package dp;

import java.util.Scanner;

public class Mcm {

    private static int helper (int[] arr, int i, int j) {

        if (i==j)
            return 0;

        int minOpns = Integer.MAX_VALUE;
        for (int k=i; k<j; k++) {
            minOpns = Math.min(minOpns, helper(arr, i, k) + helper(arr, k+1, j) + arr[i-1]*arr[k]*arr[j]);
        }
        return minOpns;
    }

    public static int matrixMultiplication (int[] arr) {
        return helper(arr, 1, arr.length-1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String arrayInput = sc.nextLine().trim();
        String[] arraySliced = arrayInput.substring(1, arrayInput.length()-1).split(", ");

        int[] arr = new int[arraySliced.length];
        int i = 0;

        for (String s : arraySliced) {
            arr[i++] = Integer.parseInt(s);
        }
        int ans = matrixMultiplication(arr);
        System.out.println(ans);
        sc.close();
    }
}
