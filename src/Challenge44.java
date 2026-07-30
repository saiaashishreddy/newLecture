import java.util.Scanner;

public class Challenge44 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("WELCOME TO ARRAY DELETION");
        int[] numArr = ArrayUtility.inputArray();
        System.out.println("ENTER THE ELEMENT U WANT TO DELETE");
        int numToDelete = input.nextInt();
        int[] newArr = deleteNumber(numArr,numToDelete);
        ArrayUtility.displayArray(newArr);
    }
    public static int[] deleteNumber(int[] numArr,int numToDelete){
        int occ = Challenge41.noofOccurences(numArr,numToDelete);
        if(occ == 0){
            return numArr;
        }
        int newSize = numArr.length - occ;
        int[] newArr = new int [newSize];
        int i;
        int j=0;
        for(i=0;i<numArr.length;i++){
            if(numArr[i] != numToDelete){
                newArr[j] = numArr[i];
                j++;
            }
        }
        return newArr;
    }
}
