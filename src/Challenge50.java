import java.util.Scanner;

public class Challenge50 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[][] numArr = ArrayUtility.input2DArray();
        long sum = sumofdiagonals(numArr);
        System.out.println("SUM OF DIAGONAL ELEMENTS IS: "+sum);

    }
    public static long sumofdiagonals(int[][] numArr){
        long leftSum = leftdiagonalSum(numArr);
        long rightSum = rightdiagonalSum(numArr);
        long sum = leftSum+rightSum;
        if(numArr.length % 2 != 0){   //means odd matrix so middle elemnts exist
            int index = numArr.length/2;
            sum -= numArr[index][index];
        }
        return sum;
    }


    public static long leftdiagonalSum(int[][] numArr){
        int sum=0;
        for(int i=0;i<numArr.length;i++){
            sum += numArr[i][i];
        }
        return sum;
    }



    public static long rightdiagonalSum(int[][] numArr){
        int sum=0;
        for(int i=0;i<numArr.length;i++){
            int col = numArr.length-1-i;
            sum+=numArr[i][col];
        }
        return sum;
    }
}
