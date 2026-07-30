import com.sun.source.tree.BreakTree;

import java.util.Scanner;

public class ArraySearching {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int arr[] = {50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60};
        System.out.println("Welcome to Array Searching!\n");
        System.out.print("Please enter the Number you want to Search: ");
        int num = input.nextInt();

        boolean isFound  = isFound(arr,num);
        if (isFound){
            System.out.println("Your Number was found in the Array List!");
        }else {
            System.out.println("Your Number was not found in the Array List!");
        }

    }
    public static boolean isFound(int arr[] , int num){
       int index = 0;
       while (index < arr.length){
           if (arr[index] == num){
               return true;
           }
           index++;
       }

        return false;
    }
}
