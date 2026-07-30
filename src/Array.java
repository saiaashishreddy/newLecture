public class Array {
    public static void main(String[] args) {
 //       int[] myArr = new int[8];
//        myArr[0] = 45;      // if you want 4th then print 3...just do -1
//        myArr[1] = 46;
//        myArr[2] = 47;
//        myArr[3] = 48;
//        myArr[4] = 49;
//        myArr[5] = 50;
//        myArr[6] = 51;
//        myArr[7] = 52;

        int[] myArr = {45,46,47,48,49,50,51,52};

//        int index = 0;
//
//        System.out.println(myArr[3]);
//        System.out.println(myArr[6]);
//        System.out.println(myArr[7]);
//        System.out.println(myArr[2]);
//        System.out.println(myArr[index]);

        //ARRAY TRAVERSAL
        int index = 0;
        while (index < myArr.length){     //u dont need to know the number
            System.out.println(myArr[index]);
            index++;
        }


        String[] strArr = new String[4];
        strArr[0] = "My String";
        strArr[1] = "Your String";
        strArr[2] = "We String";
        strArr[3] = "It String";
        System.out.println(strArr[3]);


        String[] newstrArr = {"first","second","third"};
        System.out.println(newstrArr[0]);





    }
}
