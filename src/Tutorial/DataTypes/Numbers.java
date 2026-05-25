package Tutorial.DataTypes;

public class Numbers {
    public static void main(String[] args){
        /*
        Primitive number types are divided into two groups:
        - Integer types stores whole numbers, positive or negative (such as 123 or -456),
        without decimals. Valid types are byte, short, int and long. Which type you
        should use, depends on the numeric value.
        - Floating point types represents numbers with a fractional part, containing one
        or more decimals. There are two types: float and double.
         */

        /*
        Byte - can store whole numbers from -128 to 127
             - can be used instead of int or other integer types to save memory when you
             are certain that the value will be within -128 and 127
        */
        byte myByte = 100;
        System.out.println(myByte);

        /*
        Short - can store whole numbers from -32768 to 32767
        */
        short myShort = 5000;
        System.out.println(myShort);

        /*
        Int - can store whole numbers from -2147483648 to 2147483647
        */
        int myInt = 100000;
        System.out.println(myInt);

        /*
        Long - can store whole numbers from -9223372036854775808 to 9223372036854775807
             - used when int is not large enough to store the value
             - Note that you should end the value with an "L"
        */
        long myLong = 15000000000L;
        System.out.println(myLong);

        /*
        Floating Point - use a floating point type whenever you need a number with a
                       decimal, such as 9.99 or 3.14515
                       - float and double data types can store fractional numbers
                       - Note that you should end the value with an "f" for floats and
                       "d" for doubles
        */
        float myFloat = 5.75f;
        System.out.println(myFloat);
        double myDouble = 19.99d;
        System.out.println(myDouble);

        /*
        !!!!! Use float or double?
        The precision of a floating point value indicates how many digits the value can
        have after the decimal point. The precision of float is only 6-7 decimal digits,
        while double variables have a precision of about 16 digits.

        Therefore, it is safer to use double for most calculations.
        */

        /*
        Scientific Numbers
        - A floating point number can also be a scientific number with an "e" to indicate
        the power of 10
        */
        float f1 = 35e3f;
        double d1 = 12E4d;
        System.out.println("f1 is " + f1 + " and d1 is " + d1);
    }
}
