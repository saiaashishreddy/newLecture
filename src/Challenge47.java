import java.util.Scanner;

public class Challenge47 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("FIRST ARRAY ELEMENTS: ");
        int[] arr1 = ArrayUtility.inputArray();
        System.out.println("SECOND ARRAY ELEMENTS: ");
        int[] arr2 = ArrayUtility.inputArray();

        int[] merge = mergedArr(arr1,arr2);
        System.out.println("YOUR MERGED ARRAY IS: ");
        ArrayUtility.displayArray(merge);

    }
    public static int[] mergedArr(int[] arr1,int[] arr2){
        int newSize = arr1.length+ arr2.length;
        int[] newArr = new int[newSize];
        int i=0,j=0,k=0;
        while(i<arr1.length || j<arr2.length){
            if (j == arr2.length ||
                    (i < arr1.length && arr1[i] < arr2[j])) {                                                            //if j completed then only arr1 gives elements
                newArr[k] = arr1[i];                                     // second case: both i and j not completed
                i++;
                k++;
            }else{
                newArr[k] = arr2[j];
                j++;
                k++;
            }
        }
         return newArr;
    }
}



//    if (j == arr2.length) {
//    newArr[k++] = arr1[i++];
//    }
//    else if (i == arr1.length) {
//    newArr[k++] = arr2[j++];
//    }                                  SAME CODE EXPANDED VERSION
//    else if (arr1[i] < arr2[j]) {
//    newArr[k++] = arr1[i++];
//    }
//    else {
//    newArr[k++] = arr2[j++];
//    }

