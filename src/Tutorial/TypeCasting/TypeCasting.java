package Tutorial.TypeCasting;

public class TypeCasting {
    public static void main(String[] args){
        /*
        Type casting means converting one data type into another.
        For example, turning an int into a double.

        In Java, there are two main types of casting:
        - Widening Casting (automatic) - converting a smaller type
        to a larger type size
        byte -> short -> char -> int -> long -> float -> double
        - Narrowing Casting (manual) - converting a larger type to
        a smaller type size
        double -> float -> long -> int -> char -> short -> byte
        */

        int myInt = 9;
        double myDouble = myInt; // Automatic casting: int to double

        System.out.println(myInt);
        System.out.println(myDouble);

        double myDouble2 = 9.78d;
        int myInt2 = (int) myDouble2; // Manual casting: double to int

        System.out.println(myDouble2);
        System.out.println(myInt2);

        //Real-Life example

        int maxScore = 500, userScore = 423;

        //Calculate percentage
        double percentage = (double) userScore / maxScore *100.0d;
        System.out.println("User's percentage is " + percentage);
    }
}
