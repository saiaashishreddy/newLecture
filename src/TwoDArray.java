public class TwoDArray {
    public static void main(String[] args) {

        // Initialize a 3x4 array
        int[][] myArr = new int[3][4];
        myArr[0][0] = 7;
        myArr[0][3] = 6;
        myArr[1][2] = 8;
        myArr[2][1] = 12;
        myArr[1][3] = 14;
        myArr[2][3] = 5;

        // Example 2D array
        int[][] arr = {
                {1, 2, 3, 12},
                {4, 5, 6, 11},
                {7, 8, 9, 10}
        };

        // Traversal using while loop
        int i = 0;
        while (i < arr.length) {
            int j = 0;
            while (j < arr[i].length) {
                System.out.print(arr[i][j] + " ");
                j++;
            }
            System.out.println();
            i++;
        }

        System.out.println("\nTraversal using for loop:");

        // Traversal using for loop
        for (int a = 0; a < arr.length; a++) {
            for (int b = 0; b < arr[a].length; b++) {
                System.out.print(arr[a][b] + " ");
            }
            System.out.println();
        }
    }
}