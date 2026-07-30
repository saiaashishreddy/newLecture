import java.util.Scanner;

public class Challenge41 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("WELCOME TO NUMBER OF OCCURENCES FINDER");
        int[] arr = ArrayUtility.inputArray();
        System.out.println("ENTER THE ELEMENT YOU WANT OT FIND: ");
        int key = input.nextInt();
        int occurences = noofOccurences(arr, key);
        System.out.println("The number re occured " + occurences + " times in the array");
    }

    public static int noofOccurences(int[] arr, int key) {
        int found = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                found++;
            }
        }
        return found;

    }
}

