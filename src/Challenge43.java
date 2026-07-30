import java.util.Scanner;

public class Challenge43 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("WELCOME TO SORTING CHECKER\n");
        int[] myArr = ArrayUtility.inputArray();
        boolean isInc = isIncreasing(myArr);
        boolean isDec = isDecreasing(myArr);
        if (isDec || isInc) {
            System.out.println("ARRAY IS SORTED");
        } else {
            System.out.println("ARRAT NOT SORTED");
        }

    }

    public static boolean isDecreasing(int[] myArr) {
        int i;
        for (i = 1; i < myArr.length; i++) {
            if (myArr[i] > myArr[i - 1]) {
                return false;
            }
        }
        return true;
    }

    public static boolean isIncreasing(int[] myArr) {
        int i;
        for (i = 1; i < myArr.length; i++) {
            if (myArr[i] < myArr[i - 1]) {
                return false;
            }
        }
        return true;
    }
}
