import java.util.Scanner;

public class Challenge42 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("WELCOME TO MAX AND MIN FINDING IN AN ARRAY");
        int [] arr = ArrayUtility.inputArray();
        int maximum = maxArr(arr);
        int minimum = minArr(arr);
        System.out.println("MAX AND MIN VALUES ARE "+maximum+" & "+minimum);
    }
    public static int maxArr(int[] arr){
        int i;
        int max=arr[0];
        for(i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        return max;
    }
    public static int minArr(int[] arr){
        int i;
        int min=arr[0];
        for(i=0;i<arr.length;i++){
            if(arr[i]<min){
                min=arr[i];
            }
        }
        return min;
    }
    }

