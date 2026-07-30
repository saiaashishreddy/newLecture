import java.util.Scanner;

public class Challenge46 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] myArr = ArrayUtility.inputArray();
        boolean isPalin = isPalindrome(myArr);
        if(isPalin){
            System.out.println("yes palindrome");
        }else{
            System.out.println("not palindrome");
        }
    }
    public static boolean isPalindrome(int[] myArr){
        int start = 0;                   // int n = myArr.length;
        int end = myArr.length - 1;      //for (int i = 0; i < n / 2; i++) {
                                         //if (myArr[i] != myArr[n - 1 - i]) {
                                         // return false;
        while (start < end) {
            if (myArr[start] != myArr[end]) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
}