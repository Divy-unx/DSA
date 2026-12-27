package Recursion;
import java.util.*;
public class print1ToN {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int count = 1;
        printIncrease(n,count);
    }

    static void printIncrease(int n,int count){
        if (count > n){
            return;
        }
        System.out.println(count);
        count++;
        printIncrease(n,count);

    }
}