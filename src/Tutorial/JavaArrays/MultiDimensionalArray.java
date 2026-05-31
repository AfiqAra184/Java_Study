package Tutorial.JavaArrays;
import java.util.Arrays; //To use Arrays.toString() and Arrays.deepToString()

public class MultiDimensionalArray {
    public static void main(String[] args){
        int[][] myNumbers = {{1,4,2},{3,6,8}};
        //Access by: array[row][column]
        System.out.println(myNumbers[1][2]);
        //Length
        System.out.println("Rows: " + myNumbers.length);
        System.out.println("Cols in row 0: " + myNumbers[0].length);
        System.out.println("Cols in row 1: " + myNumbers[1].length);
        for (int r = 0; r < myNumbers.length; r++){
            for (int c =0; c < myNumbers[r].length; c++){
                System.out.println("myNumbers["+r+"]["+c+"] = "+myNumbers[r][c]);
            }
        }
        for (int[] r:myNumbers){
            for (int num:r){
                System.out.println(num);
            }
        }
        for (int[] r : myNumbers) {
            System.out.println(Arrays.toString(r));
        }
        System.out.println(Arrays.deepToString(myNumbers));
    }
}
