package Recursion;

import java.util.List;
import java.util.Scanner;

public class Triangle {
    public static int solve(List<List<Integer>> triangle, int rowIndex, int columnIndex){
        // base case
        if (rowIndex == triangle.size() - 1){
            // jis value pr khade vo use path me include me krlena and wapas jao
            return triangle.get(rowIndex).get(columnIndex);
        }

        // 1 case hum solve krenge baaki recursion sambhal lega
        int downAns = solve(triangle,rowIndex + 1, columnIndex);
        int diagonalAns = solve(triangle, rowIndex + 1, columnIndex + 1);
        return triangle.get(rowIndex).get(columnIndex) + Math.min(downAns, diagonalAns);

    }
    public static int triangle(List<List<Integer>> triangle){
        int rowIndex = 0;
        int columnIndex = 0;
        return solve(triangle,rowIndex,columnIndex);
    }
    static void main() {
//        int rows = scanner.nextInt();
//        int col = scanner.nextInt();
//
//        List<List<Integer>> triangle = new ArrayList<>();
//        for (int i = 0; i < rows; i++){
//            // create a new inner list for each row
//            List<Integer> row = new ArrayList<>();
//            for (int j = 0; j < col; j++){
//                // Read integer input
//                row.add(scanner.nextInt());
//            }
//            // Add the inner list to the outer list
//            triangle.add(row);
//        }

        java.util.List<java.util.List<Integer>> triangle
                = new java.util.ArrayList<>
                (java.util.Arrays.asList
                        (new java.util.ArrayList<Integer>
                                (List.of(2)),
                                new java.util.ArrayList<Integer>
                                        (java.util.Arrays.asList(3, 4)
                                        ),
                                new java.util.ArrayList<Integer>
                                        (java.util.Arrays.asList(6, 5, 7)
                                        ),
                                new java.util.ArrayList<Integer>
                                        (java.util.Arrays.asList(4, 1, 8, 3)
                                        )
                        )
                );

        System.out.println(triangle(triangle));

    }
}
