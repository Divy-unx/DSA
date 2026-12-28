package Recursion;

import java.util.Scanner;

public class SubsequenceWithSumK {
    static boolean solve(int[] arr, int k, int sum, int index){
        // B.C
        if (index >= arr.length){
            // subsequence mill gya hai
            // or ye subs hum sum wale var me track krrhe hai
            // toh check sum
            return sum == k;
        }

        int currValue = arr[index];
        // include exclude pattern
        boolean include = solve(arr,k,sum + currValue,index + 1);
        boolean exclude = solve(arr,k,sum,index + 1);
        return include || exclude;
    }
    static boolean checkSubsequence(int[] arr, int k){
        int index = 0;
        int sum = 0;
        return solve(arr,k,sum,index);
    }
    static void main() {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < arr.length; i++){
            arr[i] = scanner.nextInt();
        }
        int k = scanner.nextInt();
        System.out.println(checkSubsequence(arr,k));
    }
}
