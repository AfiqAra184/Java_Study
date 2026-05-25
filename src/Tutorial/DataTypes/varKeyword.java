package Tutorial.DataTypes;
import java.util.ArrayList;

public class varKeyword {
    public static void main(String[] args){
        /*
        The var keyword was introduced in Java 10 (released in 2018).

        The var keyword lets the compiler automatically detect the
        types of a variable based on the value you assign to it.

        This helps you write cleaner code and avoid repeating types,
        especially for long or complex types.
        */
        var myInt = 5; //int
        var myDouble = 9.98; //double
        var myChar = 'D'; //char
        var myBoolean = true; //boolean
        var myString = "Hello"; //String
        System.out.println(myInt);
        System.out.println(myDouble);
        System.out.println(myChar);
        System.out.println(myBoolean);
        System.out.println(myString);

        /*
        !!!!Important Notes
        1. var only works when you assign a value at the same time
        (you can't declare var x; without assigning a value):

        var x; // Error
        var x = 5;  // OK

        2. Once the type is chosen, it stays the same. See example
        below:

        var x = 5;  // x is now an int
        x = 10;     // OK - still an int
        x = 9.99;   // Error - can't assign a double to an int
        */

        /*
        For simple variables, it's usually clearer to write the type
        directly (int, double, char, etc.).

        But for more complex types, such as ArrayList or HashMap, var
        can make the code shorter and easier to read:
        */

        // Without var
        ArrayList<String> cars = new ArrayList<>();
        cars.add("Volvo");
        cars.add("BMW");
        System.out.println(cars);

        // With var
        var cars2 = new ArrayList<String>();
        cars2.add("Perodua");
        cars2.add("Toyota");
        System.out.println(cars2);

    }
}
