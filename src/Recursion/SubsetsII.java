package Recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class SubsetsII {
    static void solve(int[] arr, int index, List<Integer> output, List<List<Integer>> ans){
        // B.C
        if (index >= arr.length){
            // subsequence ready hai, output wale list me
            // iss subs ko ans me daal do
            ans.add(new ArrayList<>(output));
            return;
        }
        // include-exclude pattern
        int currValue = arr[index];

        // include
        output.add(currValue);
        solve(arr,index+1,output,ans);

        // Backtracking step
        output.remove(output.size() - 1);

        // while excluding, ignore the same element and move on to the next element
        while(index + 1 < arr.length && arr[index] == arr[index + 1]){
            index++;
        }

        //exclude
        solve(arr,index+1,output,ans);

    }
    static List<List<Integer>> subset2(int[] arr){
        Arrays.sort(arr);
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> output = new ArrayList<>();
        int index = 0;
        solve(arr,index, output, ans);
        return ans;
    }
    static void main() {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < arr.length; i++){
            arr[i] = scanner.nextInt();
        }
        System.out.println(subset2(arr));
    }
}
