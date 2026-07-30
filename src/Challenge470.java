import java.util.Scanner;

public class Challenge470 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("FIRST ARRAY ELEMENTS: ");
        int[] arr1 = ArrayUtility.inputArray();
        System.out.println("SECOND ARRAY ELEMENTS: ");
        int[] arr2 = ArrayUtility.inputArray();

        int[] merge = mergedArr(arr1, arr2);
        System.out.println("YOUR MERGED ARRAY IS: ");
        ArrayUtility.displayArray(merge);
    }

    public static int[] mergedArr(int[] arr1, int[] arr2) {
        int newSize = arr1.length + arr2.length;
        int[] newArr = new int[newSize];
        int i = 0, j = 0, k = 0;

        while (i < arr1.length && j < arr2.length) {
            if (arr1[i] <= arr2[j]) {
                newArr[k] = arr1[i];
                i++;
                k++;
            } else {
                newArr[k] = arr2[j];
                j++;
                k++;
            }
        }
        while (i < arr1.length) {
            newArr[k] = arr1[i];
            i++;
            k++;
        }
        while (j < arr2.length) {
            newArr[k] = arr2[j];
            j++;
            k++;
        }
        return newArr;
    }
}

