import java.util.Scanner;

public class Challenge45 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] myArr = ArrayUtility.inputArray();
        System.out.println("THE REVERSE ARRAY IS: ");
        reverseArray(myArr);
    }

    public static void reverseArray(int[] myArr) {
        int n = myArr.length;
        int i;
        for (i = n - 1; i >= 0; i--) {
            System.out.println(myArr[i] + " ");
        }
        System.out.println();
    }
}

