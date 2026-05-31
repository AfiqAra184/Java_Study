package Methods.JavaMethods;

public class JavaScope {

    //In Java, variables are only accessible inside
    //the region where they are created. This is
    //called scope.
    public static void main(String[] args){
        // Code here CANNOT use x

        int x = 100;

        // Code here CAN use x
        System.out.println(x);

        // Code here CANNOT use y

        { // This is a block

            // Code here CANNOT use y

            int y = 100;

            // Code here CAN use y
            System.out.println(y);

        } // The block ends here

        // Code here CANNOT use y

        for (int i = 0; i < 5; i++) {
            System.out.println(i); // i is accessible here
        }

        // i is NOT accessible here
    }
}
