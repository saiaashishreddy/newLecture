import java.util.Scanner;

public class Challenge48 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[][] numArr = ArrayUtility.input2DArray();
        System.out.print("ENTER THE ELEMENT U WANT TO SEARCH: ");
        int key = input.nextInt();

        boolean isFound = finding(numArr, key);
        if (isFound) {
            System.out.println("ELEMENT FOUND!");
        } else {
            System.out.println("ELEMENT NOT FOUND!");
        }
    }

    public static boolean finding(int[][] numArr, int key) {
        int i,j;
        for (i = 0; i < numArr.length; i++) {         //numArr.length----->no of rows
            for (j = 0; j < numArr[i].length; j++) {  //numArr[i].length-->no of columns
                if (numArr[i][j] == key) {
                    return true;
                }

            }
        }
        return false;
    }
}
