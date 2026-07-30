import java.util.Scanner;

public class ArrayUtility {
    public static int[] inputArray() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the no of elements: ");
        int size = input.nextInt();
        int[] nums = new int[size];
        int i = 0;
        while (i < size) {
            System.out.print("Enter element no " + (i + 1) + " :");
            nums[i] = input.nextInt();
            i++;
        }
        return nums;
    }

    public static void displayArray(int[] numArray) {
        for (int i = 0; i < numArray.length; i++) {
            System.out.print(numArray[i] + " ");
        }
        System.out.println();
    }

    public static int[][] input2DArray(){
        Scanner input = new Scanner(System.in);

        System.out.print("ENTER NO OF ROWS: ");
        int rows = input.nextInt();
        System.out.print("ENTER NO OF COLUMNS: ");
        int columns = input.nextInt();
        int[][] numArr = new int[rows][columns];
        System.out.print("ENTER THE 2D ARRAY ELEMENTS: \n");
        int i,j;
        for(i=0;i<rows;i++){
            for(j=0;j<columns;j++){
                System.out.print("ENTER ELEMENT OF ROW "+i+" COLUMN "+j+" :");
                numArr[i][j] =input.nextInt();
            }
        }
        return numArr;
    }
}

