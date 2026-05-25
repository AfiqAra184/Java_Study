package Tutorial.Variables;

public class Variables {
    public static void main(String[] args){
        /*
        String - stores text, such as "Hello". String values are surrounded by double quotes
        int - stores integers (whole numbers), without decimals, such as 123 or -123
        float - stores floating point numbers, with decimals, such as 19.99 or -19.99
        char - stores single characters, such as 'a' or 'B'. Char values are surrounded by single quotes
        boolean - stores values with two states: true or false

        Basic syntax:
        type variableName = value;
         */

        String name = "John";
        int myNum;
        myNum = 15;
        float myFloatNum = 5.99f;
        char myLetter = 'D';
        boolean myBool = true;
        System.out.println(name);
        System.out.println(myNum);
        System.out.println(myFloatNum);
        System.out.println(myLetter);
        System.out.println(myBool);
        //Overwrite myNum
        myNum = 17;
        System.out.println(myNum);
        /*
        If you don't want others (or yourself) to overwrite existing values,
        use the final keyword (this will declare the variable as "final" or
        "constant", which means unchangeable and read-only)
         */
        final int myNum2 = 18;
    }
}
