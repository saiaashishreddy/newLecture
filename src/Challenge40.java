import java.util.Scanner;

public class Challenge40 {
    public static void main(String[] args) {
        System.out.println("Welcome to Array Sum and Average!");
        int[] numArray = ArrayUtility.inputArray();
        long sum = sum(numArray);
        int average = average(numArray);
        System.out.println("Sum is:" + sum);
        System.out.println("Average is:" + average);
    }

    public static long sum(int[] numArray) {
        long sum = 0;
        int i = 0;
        while (i < numArray.length) {
            sum += numArray[i];
            i++;
        }
        return sum;
    }

    public static int average(int[] numArray) {
        long sum = sum(numArray);
        long avg = (sum/ numArray.length);
        return (int) avg;
    }
}