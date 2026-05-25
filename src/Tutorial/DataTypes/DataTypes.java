package Tutorial.DataTypes;

public class DataTypes {
    public static void main(String[] args){
        /*
        Data types are divided into two groups:
        ~ Primitive data types - includes byte, short, int, long, float, double, boolean and char
        ~ Non-primitive data types - such as String, Arrays and Classes (you will learn more about these in a later chapter)

        There are eight primitive data types in Java:
        |-----------|---------------------------------------------------------------------------------|
        |Data Type	|Description                                                                      |
        |-----------|---------------------------------------------------------------------------------|
        |byte	    |Stores whole numbers from -128 to 127                                            |
        |short	    |Stores whole numbers from -32,768 to 32,767                                      |
        |int	    |Stores whole numbers from -2,147,483,648 to 2,147,483,647                        |
        |long	    |Stores whole numbers from -9,223,372,036,854,775,808 to 9,223,372,036,854,775,807|
        |float	    |Stores fractional numbers. Sufficient for storing 6 to 7 decimal digits          |
        |double	    |Stores fractional numbers. Sufficient for storing 15 to 16 decimal digits        |
        |boolean	|Stores true or false values                                                      |
        |char	    |Stores a single character/letter or ASCII values                                 |
        |-----------|---------------------------------------------------------------------------------|
        */

        int myNum = 5;
        float myFloatNum =5.99f;
        char myLetter = 'D';
        boolean myBool = true;
        String myText = "Hello";
        System.out.println("Integer (whole number) is " + myNum);
        System.out.println("Floating point number is " + myFloatNum);
        System.out.println("Character is " + myLetter);
        System.out.println("Boolean is " + myBool);
        System.out.println("String is " + myText);
    }
}
