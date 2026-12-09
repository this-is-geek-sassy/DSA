// https://www.geeksforgeeks.org/problems/matrix-chain-multiplication0303/1

package dp;

import java.util.Scanner;

public class Mcm {

    private static int helper (int[] arr, int i, int j, int[][] memory) {

        if (i==j)
            return 0;

        if (memory[i][j] != -1)
            return memory[i][j];

        int minOpns = Integer.MAX_VALUE;
        for (int k=i; k<j; k++) {
            minOpns = Math.min(minOpns, helper(arr, i, k, memory) + helper(arr, k+1, j, memory) + arr[i-1]*arr[k]*arr[j]);
        }
        memory[i][j] = minOpns;
        return minOpns;
    }

    public static int matrixMultiplication (int[] arr) {
        
        int[][] memory = new int[arr.length][arr.length];

        for (int i=0; i<memory.length; i++) {
            for (int j=0; j<memory[0].length; j++) {
                if (i==j)
                    memory[i][i] = 0;
                else
                    memory[i][j] = -1;
            }
        }

        return helper(arr, 1, arr.length-1, memory);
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
